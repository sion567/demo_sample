package com.example.demo.controller;

import com.example.demo.controller.base.BaseController;
import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.entity.User;
import com.example.demo.utils.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserController extends BaseController {

    private final UserService userService;

    private final JwtUtil jwtUtil;

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(request);
        return ResponseEntity.ok(new ApiResponse<>(true, "注册成功", user.getUserId()));
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            String token = userService.authenticate(request);
            LoginResponse response = new LoginResponse(token, jwtUtil.extractExpiration(token));
            return ResponseEntity.ok(new ApiResponse<>(true, "登录成功", response));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7); // Remove "Bearer "
            Long userId = jwtUtil.extractUserId(token);
            User user = userService.findById(userId);
            return ResponseEntity.ok(new ApiResponse<>(true, "获取成功", user));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "无效令牌", null));
        }
    }

    /**
     * 修改密码
     */
    @PutMapping("/change-password")
    public ResponseEntity<?> changePassword(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody ChangePasswordRequest request) {
        try {
            String token = authHeader.substring(7);
            Long userId = jwtUtil.extractUserId(token);
            userService.changePassword(userId, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "密码修改成功", null));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    /**
     * 管理员获取所有用户
     */
    @GetMapping
    public ResponseEntity<?> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {
        try {
            List<User> users = userService.findAll(page, size, keyword);
            long total = userService.count(keyword);
            PageResponse<User> response = new PageResponse<>(users, total, page, size);
            return ResponseEntity.ok(new ApiResponse<>(true, "查询成功", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "查询失败", null));
        }
    }

    /**
     * 管理员更新用户信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request) {
        try {
            User user = userService.update(id, request);
            return ResponseEntity.ok(new ApiResponse<>(true, "更新成功", user));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    /**
     * 管理员删除用户
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "删除成功", null));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    /**
     * 重置用户密码(管理员功能)
     */
    @PutMapping("/{id}/reset-password")
    public ResponseEntity<?> resetPassword(@PathVariable Long id) {
        try {
            userService.resetPassword(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "密码重置成功", null));
        } catch (BusinessException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @GetMapping("/{username}")
    public Mono<ResponseEntity<ApiResponse<User>>> getUser(@PathVariable String username) {
        return Mono.fromCallable(() -> userService.getByUsername(username))
                .subscribeOn(Schedulers.boundedElastic())
                .map(user -> ResponseEntity.ok(ApiResponse.success(user))) // HTTP 200 + 业务 Success
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error(404, "用户不存在")));


    }

    @GetMapping("/admin/users")
    public Mono<ResponseEntity<ApiResponse<List<User>>>> list() {
        return async(() -> userService.findAll()); // 只需要传同步逻辑进去
    }
}
