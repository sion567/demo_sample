package cn.example.adapter.mybatis.dal.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public abstract class DeletedEntity extends BaseAuditEntity {
    @TableLogic(value = "0", delval = "1") // 逻辑删除注解：0有效，1删除
    private Integer isDeleted;
}
