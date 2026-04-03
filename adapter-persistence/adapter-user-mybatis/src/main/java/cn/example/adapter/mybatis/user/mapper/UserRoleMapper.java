package cn.example.adapter.mybatis.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import cn.example.adapter.mybatis.user.entity.UserRole;

@Mapper
public interface UserRoleMapper extends BaseMapper<UserRole> {
}
