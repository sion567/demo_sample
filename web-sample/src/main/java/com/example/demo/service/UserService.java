package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;

    public User getByUsername(String username) {
        return userMapper.selectByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("用户不存在"));
    }
}
