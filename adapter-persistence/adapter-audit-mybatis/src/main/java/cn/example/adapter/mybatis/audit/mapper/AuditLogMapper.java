package cn.example.adapter.mybatis.audit.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import cn.example.adapter.mybatis.audit.entity.AuditLogEntity;

@Mapper
public interface AuditLogMapper extends BaseMapper<AuditLogEntity> {
//    @Insert("""
//            INSERT INTO SYS_AUDIT_LOG(USER_NAME,OP_MODULE,OP_TYPE,OP_CONTENT,REQ_PARAM,IP)
//            VALUES(#{userName},#{opModule},#{opType},#{opContent},#{reqParam},#{ip})
//            """)
//    void insert(AuditLogEntity log);
}
