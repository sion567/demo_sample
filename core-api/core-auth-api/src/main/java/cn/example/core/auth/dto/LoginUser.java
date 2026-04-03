package cn.example.core.auth.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * 登录用户身份权限 DTO (存在于 Session/Redis/Context 中)
 */
@Data
public class LoginUser implements Serializable {
    private Long id;

    private String username;
    private String password;// 用于登录校验

    private Integer status; // 0:正常, 1:禁用, 2:锁定

    private Set<String> roles;       // 角色：ADMIN, USER
    private Set<String> permissions; // 权限：user:add, system:config:edit

    // 新項目的特定字段（如 IDCard, VipLevel，喜好）
    private Map<String, Object> attributes = new HashMap<>();
}