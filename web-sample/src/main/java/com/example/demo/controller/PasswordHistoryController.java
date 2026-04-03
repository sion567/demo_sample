package com.example.demo.controller;

import com.example.demo.entity.PasswordHistory;
import com.example.demo.service.PasswordHistoryService;
import com.example.demo.utils.JwtUtils;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/password-history")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PasswordHistoryController {

    private final PasswordHistoryService passwordHistoryService;

    private final JwtUtils jwtUtils;

    /**
     * 获取当前用户的密码历史
     */
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUserPasswordHistory(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam(defaultValue = "10") int limit) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtUtils.extractUserId(token);
            List<PasswordHistory> histories = passwordHistoryService.findByUserId(userId, limit);
            return ResponseEntity.ok(new ApiResponse<>(true, "查询成功", histories));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "查询失败", null));
        }
    }

    /**
     * 管理员查看用户密码历史
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserPasswordHistory(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "20") int limit) {
        try {
            List<PasswordHistory> histories = passwordHistoryService.findByUserId(userId, limit);
            return ResponseEntity.ok(new ApiResponse<>(true, "查询成功", histories));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "查询失败", null));
        }
    }

    /**
     * 清理过期密码历史记录
     */
    @DeleteMapping("/cleanup")
    public ResponseEntity<?> cleanupExpiredHistories(
            @RequestParam(required = false, defaultValue = "365") int days) {
        try {
            int deletedCount = passwordHistoryService.cleanupExpired(days);
            return ResponseEntity.ok(new ApiResponse<>(true,
                    "清理完成，共删除" + deletedCount + "条记录", deletedCount));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "清理失败", null));
        }
    }
}
