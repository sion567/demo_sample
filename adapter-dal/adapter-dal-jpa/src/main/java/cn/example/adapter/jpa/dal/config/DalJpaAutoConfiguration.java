package cn.example.adapter.jpa.dal.config;

import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import jakarta.persistence.EntityManager;

@Configuration
@EnableJpaAuditing
@ConditionalOnClass(EntityManager.class)
@AutoConfigureAfter(DataSourceAutoConfiguration.class)
public class DalJpaAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean
    public AuditorAware<Long> auditorAware() {
        return new AuditAwareImpl(); // 基础设施层的实现
    }
}