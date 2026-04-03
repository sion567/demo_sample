package cn.example.core.audit.provider;

import cn.example.core.audit.dto.AuditLogDTO;

public interface AuditLogProvider {
    void record(AuditLogDTO dto);

}
