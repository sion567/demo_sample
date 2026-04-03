package cn.example.adapter.mybatis.user.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

@Data
@TableName("sys_user_password_history")
public class PasswordHistory {
    private Long id;
    private Long userId;
    private String passwordHash;
    private String salt;
    private LocalDateTime createTime;
}
