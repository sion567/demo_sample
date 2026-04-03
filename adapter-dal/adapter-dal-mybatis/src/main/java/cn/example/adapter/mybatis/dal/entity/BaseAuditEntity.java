package cn.example.adapter.mybatis.dal.entity;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;

@Getter
@Setter
public abstract class BaseAuditEntity extends BaseTimeEntity {
    @TableField(fill = FieldFill.INSERT) // 插入时自动填充
    private Long createBy;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Long updateBy;
}
