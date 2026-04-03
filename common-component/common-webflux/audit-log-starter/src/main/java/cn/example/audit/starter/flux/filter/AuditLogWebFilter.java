package cn.example.audit.starter.flux.config.filter;

import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import cn.example.core.audit.dto.AuditLogDTO;
import cn.example.core.user.security.SecurityContextAdapter;
import cn.example.logic.service.audit.service.AuditService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Slf4j
@RequiredArgsConstructor
public class AuditLogWebFilter implements WebFilter {
    private final AuditService service;
    private final SecurityContextAdapter securityAdapter;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        long beginTime = System.currentTimeMillis();

        return chain.filter(exchange).doFinally(signalType -> {
            long executeTime = System.currentTimeMillis() - beginTime;
            saveLog(exchange, executeTime);
        });
    }

    private void saveLog(ServerWebExchange exchange, long time) {
        AuditLogDTO dto = new AuditLogDTO();
        dto.setIp(exchange.getRequest().getRemoteAddress().getHostString());
        dto.setMethod(exchange.getRequest().getMethod().name());
        dto.setExecutionTime(time);
        if (securityAdapter.isAuthenticated()) {
            dto.setUserId(securityAdapter.getCurrentUserId());
        } else {
            dto.setUserId(0L); // 匿名或系統操作
        }
        Mono.fromRunnable(() -> service.record(dto))
                .subscribeOn(Schedulers.boundedElastic())
                .subscribe(); // 独立订阅，不影响主流程响应速度
    }
}
