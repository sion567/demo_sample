package cn.example.adapter.jpa.user.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import cn.example.adapter.jpa.user.entity.Menu;

public interface MenuRepository extends JpaRepository<Menu, Long> {
}
