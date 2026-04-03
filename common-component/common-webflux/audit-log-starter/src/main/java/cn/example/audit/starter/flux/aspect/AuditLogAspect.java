package cn.example.audit.starter.flux.aspect;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;

import cn.example.core.audit.annotation.AuditLog;
import cn.example.core.audit.dto.AuditLogDTO;
import cn.example.core.user.security.SecurityContextAdapter;
import cn.example.logic.service.audit.service.AuditService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Aspect
@Slf4j
@RequiredArgsConstructor
public class AuditLogAspect {
    private final AuditService service;
    private final SecurityContextAdapter securityAdapter;

    @Around("@annotation(auditLog)")
    public Object doAudit(ProceedingJoinPoint joinPoint, AuditLog auditLog) throws Throwable {
        long beginTime = System.currentTimeMillis();
        Object result = joinPoint.proceed(); // 执行业务逻辑
        long time = System.currentTimeMillis() - beginTime;

        // 针对 WebFlux 返回的 Mono 进行拦截
        if (result instanceof Mono<?> wildcardMono) {
            Mono<Object> mono = (Mono<Object>) wildcardMono;
            return Mono.deferContextual(ctx -> {
                // 1. 从 Reactive 上下文获取当前用户信息
                return ReactiveSecurityContextHolder.getContext()
                        // 1. 使用 flatMap + Mono.justOrEmpty 优雅处理 null
                        // 如果 Authentication 为 null，这个流会变成“空”，后续操作自动跳过
                        .flatMap(context -> Mono.justOrEmpty(context.getAuthentication()))
                        // 2. 此时 auth 已经是非空的了
                        .flatMap(auth -> mono.doOnSuccess(res -> {
                            saveLog(joinPoint, auditLog, auth, time, "SUCCESS");
                        }).doOnError(e -> {
                            saveLog(joinPoint, auditLog, auth, time, "FAIL: " + e.getMessage());
                        }))
                        // 3. 兜底处理：如果用户未登录（即 context 或 auth 为空）
                        // 如果你希望未登录也记日志，可以加上 .switchIfEmpty
                        .switchIfEmpty(mono.doOnTerminate(() -> {
                            // 处理匿名用户或未登录逻辑
                            // saveLog(joinPoint, auditLog, null, "ANONYMOUS");
                        }));
            });

//            return ((Mono<?>) joinPoint.proceed())
//                    .flatMap(result ->
//                            // 从 Reactor Context 异步获取用户 ID
//                            securityAdapter.getCurrentUserIdMono()
//                                    .doOnNext(userId -> LogEventPublisher.publish(userId, auditLog, result))
//                                    .thenReturn(result)
//                                    .defaultIfEmpty(result)
//                    );

        }
        return result;
    }

    private void saveLog(ProceedingJoinPoint joinPoint, AuditLog auditLog, Authentication auth, long time, String status) {

        String module = auditLog.module();
        String type = auditLog.type();
        String content = auditLog.content();

        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String username = auth != null ? auth.getName() : "anonymous";
        String ip = auth != null ? (String) auth.getDetails() : "";

        AuditLogDTO dto = new AuditLogDTO();
//        dto.setOperation(auditLog.value());
        dto.setMethod(signature.getDeclaringTypeName() + "." + signature.getName());
        dto.setParams(Arrays.toString(joinPoint.getArgs()));
        dto.setExecutionTime(time);
        dto.setIp(ip);

        securityAdapter.isAuthenticated()
                .flatMap(x -> {
                    if (Boolean.TRUE.equals(x)) {
                        // 已认证：获取真正的 ID
                        return securityAdapter.getCurrentUserId();
                    } else {
                        // 未认证：直接返回系统操作 ID
                        return Mono.just(0L);
                    }
                })
                .doOnNext(dto::setUserId);

        dto.setCreateTime(LocalDateTime.now());

        Mono.fromRunnable(() -> service.record(dto))
                .subscribeOn(Schedulers.boundedElastic())
                .subscribe(); // 独立订阅，不影响主流程响应速度
    }
}
