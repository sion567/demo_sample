package cn.example.core.audit.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class AuditLogDTO {
    private String operation;
    private String method;
    private String params;
    private Long executionTime;
    private String ip;
    private Long userId;
    private LocalDateTime createTime;
}
