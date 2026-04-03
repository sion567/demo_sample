package com.example.demo.controller;

import com.example.demo.annotation.AuditLog;
import com.example.demo.dto.UserRoleRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UserAuthController {

    // 只有安全管理员能分配角色
    @PostMapping("/assign-role")
    @PreAuthorize("hasRole('SECURITY')")
    @AuditLog(module = "用户管理", type = "SELECT", content = "")
    public String assign(@RequestBody UserRoleRequest req) {
        return "权限分配成功";
    }
}
