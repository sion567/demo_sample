package cn.example.adapter.mybatis.user.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

@Data
@TableName("sys_menu")
public class Menu {
    private Long id;
    private Long parentId;
    private String menuName;
    private String path;
    private String perms;
    private Integer type;
    private Integer sort;
    private LocalDateTime createTime;
}
