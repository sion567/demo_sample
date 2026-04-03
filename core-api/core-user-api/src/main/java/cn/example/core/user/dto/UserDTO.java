package cn.example.core.user.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public class UserDTO implements Serializable {
    private Long id;
    private String username;
    private String nickname; // 昵称
    private String avatar;   // 头像
    private String email;
    private Integer gender;  // 性别
    private LocalDateTime lastLoginTime; // 业务展示用
}
