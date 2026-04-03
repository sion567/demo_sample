package cn.example.adapter.jpa.user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cn.example.adapter.jpa.user.entity.UserRole;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    List<UserRole> findByUserId(Long userId);
}