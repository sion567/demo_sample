package cn.example.adapter.mybatis.list.mapper;

import java.util.List;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import cn.example.adapter.mybatis.list.entity.BlackWhiteListEntity;


@Mapper
public interface BlackWhiteListMapper extends BaseMapper<BlackWhiteListEntity> {
    List<String> selectEnabledValues(@Param("type") String type, @Param("listType") Integer listType);
}
