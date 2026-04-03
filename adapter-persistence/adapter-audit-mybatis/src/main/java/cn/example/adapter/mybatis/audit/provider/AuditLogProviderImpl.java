package cn.example.adapter.mybatis.audit.provider;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.stereotype.Service;

import cn.example.adapter.mybatis.audit.converter.AuditLogConverter;
import cn.example.adapter.mybatis.audit.entity.AuditLogEntity;
import cn.example.adapter.mybatis.audit.mapper.AuditLogMapper;
import cn.example.core.audit.dto.AuditLogDTO;
import cn.example.core.audit.provider.AuditLogProvider;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@ConditionalOnClass(name = "org.apache.ibatis.session.SqlSession")
public class AuditLogProviderImpl implements AuditLogProvider {
    private final AuditLogMapper mapper;
    private final AuditLogConverter converter;
    @Override
    public void record(AuditLogDTO dto) {
        AuditLogEntity entity = converter.toEntity(dto);
        mapper.insert(entity);
    }

}
