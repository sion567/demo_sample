package cn.example.adapter.jpa.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cn.example.adapter.jpa.user.entity.PasswordHistory;

public interface PasswordHistoryRepository extends JpaRepository<PasswordHistory, Long> {
}
