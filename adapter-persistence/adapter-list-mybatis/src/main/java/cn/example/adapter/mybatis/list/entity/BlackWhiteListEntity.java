package cn.example.adapter.mybatis.list.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

@Data
@TableName("sys_black_white_list")
public class BlackWhiteListEntity {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String type;
    private Integer listType; // 1白 2黑
    private String value;
    private Integer status;
    private String remark;

    private String createBy;
    private LocalDateTime createTime;
    private String updateBy;
    private LocalDateTime updateTime;
}
