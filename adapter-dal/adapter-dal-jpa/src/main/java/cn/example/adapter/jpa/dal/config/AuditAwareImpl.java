package cn.example.adapter.jpa.dal.config;

import java.util.Optional;

import org.springframework.data.domain.AuditorAware;

/**
 * 审计员感知实现：告诉 JPA 当前操作人是谁
 */
public class AuditAwareImpl implements AuditorAware<Long> {
    @Override
    public Optional<Long> getCurrentAuditor() {
        // 这里对接你的 Security 上下文
        // 比如：return Optional.ofNullable(SecurityUtils.getCurrentUserId());

        // 临时模拟：假设当前用户 ID 是 1
        return Optional.of(1L);
    }
}
