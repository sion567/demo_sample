package cn.example.adapter.mybatis.audit.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;

import cn.example.adapter.mybatis.dal.entity.BaseAuditEntity;
import lombok.Data;

@Data
@TableName("sys_audit_log")
public class AuditLogEntity extends BaseAuditEntity {
    private String userName;
    private String opModule;
    private String opType;
    private String opContent;
    private String reqParam;
    private String ip;
    private LocalDateTime time = LocalDateTime.now();
}
