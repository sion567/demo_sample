package cn.example.list.starter.flux.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication.Type;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

import cn.example.list.starter.flux.filter.FluxIpFilter;
import cn.example.logic.service.list.service.BlackWhiteListService;


@Configuration
@ConditionalOnWebApplication(type = Type.REACTIVE)
public class FluxAutoConfiguration {

    @Autowired
    private BlackWhiteListService service;

    /**
     * 注册 IP 黑白名单过滤器 (WebFlux 必须用 WebFilter)
     */
    @Bean
    @Order(-100) // 优先级调高，在业务逻辑前拦截
    public FluxIpFilter fluxIpFilter() {
        return new FluxIpFilter(service);
    }
}
