package cn.example.adapter.mybatis.user.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

@Data
@TableName("sys_user")
public class User {
    private Long id;
    private String userCard;
    private String userName;
    private String passwordHash;
    private String salt;
    private String email;
    private String phone;
    private String realName;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private LocalDateTime lastLoginTime;
    private Integer loginFailureCount;
    private LocalDateTime accountLockedUntil;
}
