package cn.example.logic.service.audit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import cn.example.core.audit.dto.AuditLogDTO;
import cn.example.core.audit.provider.AuditLogProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditService {
    private final AuditLogProvider provider;

    /**
     * 记录日志
     * @param dto
     */
    @Async("auditExecutor")
    public void record(AuditLogDTO dto) {
        try {
            if (shouldIgnore(dto)) return;
            provider.record(dto);
            log.debug("审计日志异步保存成功：{}", dto.getOperation());
        } catch (Exception e) {
            log.error("审计日志保存失敗", e);
        }
    }

    private boolean shouldIgnore(AuditLogDTO dto) {
        // 這裡可以寫邏輯：比如 GET 請求不記錄，或者特定方法不記錄
        return false;
    }

    /**
     * 查詢邏輯（供後台管理界面調用）
     */
//    PageResult<AuditLogDTO> findPage(AuditLogQuery query);
}
