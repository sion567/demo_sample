package cn.example.adapter.mybatis.token.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import cn.example.adapter.mybatis.token.entity.TokenEntity;
import cn.example.core.token.constant.TokenType;
import cn.example.core.token.dto.TokenDTO;

// unmappedTargetPolicy = ReportingPolicy.IGNORE 忽略 DTO 中没有但 Entity 中有的字段
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TokenConverter {
    /**
     * Entity 转 DTO (查询时用)
     * @param entity
     * @return
     */
    @Mapping(source = "token", target = "accessToken") // 源字段 token 映射到 目标字段 accessToken
    TokenDTO toDto(TokenEntity entity);

    /**
     * DTO 转 Entity (保存时用)
     * @param dto
     * @return
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(source = "accessToken", target = "token")
    @Mapping(target = "id", ignore = true) // 保存时通常忽略 ID
    @Mapping(target = "tokenType", constant = "BEARER") // 可以设置默认常量
    @Mapping(target = "revoked", constant = "false")
    @Mapping(target = "expired", constant = "false")
    TokenEntity toEntity(TokenDTO dto);

    /**
     * 支持 JWT/OPAQUE 转换
     */
    @Named("determineType")
    default TokenType determineType(String token) {
        if (token != null && token.contains(".")) {
            return TokenType.JWT;
        }
        return TokenType.OPAQUE;
    }
}
