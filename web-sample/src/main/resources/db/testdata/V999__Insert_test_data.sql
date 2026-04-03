
-- 插入测试用户数据
INSERT INTO sys_user (username, password_hash, salt, email, phone, real_name, status) VALUES
                                                                                          ('admin', '$2a$10$abcdefghijklmnopqrstuvwxABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789', 'salt123', 'admin@example.com', '13800138000', '管理员', 1),
                                                                                          ('testuser', '$2a$10$abcdefghijklmnopqrstuvwxABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789', 'salt456', 'test@example.com', '13800138001', '测试用户', 1),
                                                                                          ('lockeduser', '$2a$10$abcdefghijklmnopqrstuvwxABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789', 'salt789', 'locked@example.com', '13800138002', '锁定用户', 1);

-- 插入测试角色数据
INSERT INTO sys_role (role_name, role_code, description, status) VALUES
                                                                     ('管理员', 'ROLE_ADMIN', '系统管理员角色', 1),
                                                                     ('普通用户', 'ROLE_USER', '普通用户角色', 1),
                                                                     ('访客', 'ROLE_GUEST', '访客角色', 1);

-- 插入用户角色关联数据
INSERT INTO sys_user_role (user_id, role_id) VALUES
                                                 (1, 1), -- admin -> 管理员
                                                 (2, 2), -- testuser -> 普通用户
                                                 (3, 2); -- lockeduser -> 普通用户

-- 插入密码历史测试数据
INSERT INTO user_password_history (user_id, password_hash, salt, create_time) VALUES
                                                                                  (1, '$2a$10$abcdefghijklmnopqrstuvwxABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789', 'salt123', DATEADD('DAY', -30, CURRENT_TIMESTAMP)),
                                                                                  (1, '$2a$10$abcdefghijklmnopqrstuvwxABCDEFGHIJKLMNOPQRSTUVWXYZ9876543210', 'salt124', DATEADD('DAY', -20, CURRENT_TIMESTAMP)),
                                                                                  (2, '$2a$10$abcdefghijklmnopqrstuvwxABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789', 'salt456', DATEADD('DAY', -15, CURRENT_TIMESTAMP));
