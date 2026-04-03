package cn.example.adapter.jpa.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cn.example.adapter.jpa.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUserName(String userName);
}
