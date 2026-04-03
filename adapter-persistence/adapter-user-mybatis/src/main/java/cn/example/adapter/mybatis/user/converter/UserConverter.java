package cn.example.adapter.mybatis.user.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import cn.example.adapter.mybatis.user.entity.User;
import cn.example.core.user.dto.UserDTO;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserConverter {
    /**
     * 场景 1：转为普通用户 DTO (给前端看，不含密码)
     */
//    @Mapping(target = "fullName", expression = "java(userDO.getFirstName() + \" \" + userDO.getLastName())")
//    @Mapping(target = "idCardNo", ignore = true)
    UserDTO toDto(User userDO);

    /**
     * 场景 2：转为登录用户 (Security 认证用，包含密码)
     */
    @Mapping(target = "password", source = "passwordHash") // 映射字段名不一致的情况
    @Mapping(target = "permissions", ignore = true)        // 权限通常需要额外查表，这里先忽略
    LoginUser toLoginUser(User userDO);
    User toEntity(UserDTO dto);
}
