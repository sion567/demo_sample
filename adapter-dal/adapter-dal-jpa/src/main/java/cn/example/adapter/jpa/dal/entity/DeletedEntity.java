package cn.example.adapter.jpa.dal.entity;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
// 这里的 logic_deleted 是数据库字段名
public abstract class DeletedEntity extends BaseAuditEntity {

    /**
     * 是否删除：0-未删除，1-已删除
     */
    private Integer isDeleted = 0;
}
