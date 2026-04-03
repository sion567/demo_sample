package cn.example.adapter.mybatis.token.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import cn.example.adapter.mybatis.dal.entity.BaseTimeEntity;
import cn.example.core.token.constant.TokenType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("sys_token")
public class TokenEntity extends BaseTimeEntity {
    public Integer id;

    public String token;

    @TableField("token_type") // MP 会自动调用 getCode() 存入数据库
    public TokenType tokenType = TokenType.JWT;

    public boolean revoked;

    public boolean expired;

    private Long userId;
}
