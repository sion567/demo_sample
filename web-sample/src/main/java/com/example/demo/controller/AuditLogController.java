package com.example.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/logs")
public class AuditLogController {

    // 只有审计员能看日志
    @GetMapping("/view")
    @PreAuthorize("hasRole('AUDITOR')")
    public String listLogs() {
        return "审计日志列表";
    }

    // 安全管理员和审计管理员都不能修改日志，系统管理员也没有权限
    // 权限设计上，日志应当是“只读且不可删”的
}