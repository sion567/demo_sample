package cn.example.adapter.mybatis.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import cn.example.adapter.mybatis.user.entity.Role;

@Mapper
public interface RoleMapper extends BaseMapper<Role> {
}
