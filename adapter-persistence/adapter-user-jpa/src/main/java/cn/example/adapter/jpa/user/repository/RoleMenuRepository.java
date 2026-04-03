package cn.example.adapter.jpa.user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cn.example.adapter.jpa.user.entity.RoleMenu;

public interface RoleMenuRepository extends JpaRepository<RoleMenu, Long> {
    List<RoleMenu> findByRoleId(Long roleId);
}