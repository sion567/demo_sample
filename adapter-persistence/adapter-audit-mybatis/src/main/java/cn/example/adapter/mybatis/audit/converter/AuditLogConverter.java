package cn.example.adapter.mybatis.audit.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import cn.example.adapter.mybatis.audit.entity.AuditLogEntity;
import cn.example.core.audit.dto.AuditLogDTO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AuditLogConverter {

    @Mapping(target = "id", ignore = true)
    AuditLogEntity toEntity(AuditLogDTO dto);

    AuditLogDTO toDto(AuditLogEntity entity);
}
