package cn.example.audit.starter.flux.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication.Type;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import cn.example.audit.starter.flux.aspect.AuditLogAspect;
import cn.example.core.user.security.SecurityContextAdapter;
import cn.example.logic.service.audit.service.AuditService;
import cn.example.audit.starter.flux.config.filter.AuditLogWebFilter;

@Configuration
@EnableAspectJAutoProxy
@ConditionalOnWebApplication(type = Type.REACTIVE)
public class AuditLogMvcAutoConfiguration {

    @Bean
    public AuditLogWebFilter auditLogWebFilter(AuditService auditService, SecurityContextAdapter securityAdapter) {
        return new AuditLogWebFilter(auditService, securityAdapter);
    }

    @Bean
    public AuditLogAspect auditLogAspect(AuditService service, SecurityContextAdapter securityAdapter) {
        return new AuditLogAspect(service, securityAdapter);
    }
}