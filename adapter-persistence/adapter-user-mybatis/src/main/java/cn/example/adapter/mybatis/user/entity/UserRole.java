package cn.example.adapter.mybatis.user.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

@Data
@TableName("sys_user_role")
public class UserRole {
    private Long id;
    private Long userId;
    private Long roleId;
    private LocalDateTime createTime;
}
