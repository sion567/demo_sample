package cn.example.adapter.jpa.user.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sys_menu")
public class Menu {
    @Id
    private Long id;
    private Long parentId;
    private String menuName;
    private String path;
    private String perms;
    private Integer type;
    private Integer sort;
    private LocalDateTime createTime;
}
