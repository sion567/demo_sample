package cn.example.adapter.mybatis.dal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class BaseEntity {
    @TableId(type = IdType.ASSIGN_ID) // 默认使用雪花算法 ID
    private Long id;
}
