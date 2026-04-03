CREATE TABLE sys_user (
id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
user_card VARCHAR(50) NOT NULL COMMENT '用户ID',
user_name VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
password_hash VARCHAR(255) NOT NULL COMMENT '密码哈希值',
salt VARCHAR(64) NOT NULL COMMENT '密码盐值',
email VARCHAR(100) COMMENT '邮箱',
phone VARCHAR(20) COMMENT '手机号',
real_name VARCHAR(50) COMMENT '真实姓名',
status TINYINT DEFAULT 1 COMMENT '用户状态(0-禁用,1-正常)',
create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
last_login_time TIMESTAMP NULL COMMENT '最后登录时间',
login_failure_count INT DEFAULT 0 COMMENT '登录失败次数',
account_locked_until TIMESTAMP NULL COMMENT '账户锁定截止时间'
) COMMENT '系统用户表';

-- 创建索引
CREATE INDEX idx_username ON sys_user(username);
CREATE INDEX idx_email ON sys_user(email);
CREATE INDEX idx_phone ON sys_user(phone);

CREATE TABLE user_password_history (
id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
user_id BIGINT NOT NULL COMMENT '用户ID',
password_hash VARCHAR(255) NOT NULL COMMENT '历史密码哈希值',
salt VARCHAR(64) NOT NULL COMMENT '历史密码盐值',
create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
CONSTRAINT fk_password_history_user FOREIGN KEY (user_id) REFERENCES sys_user(id) ON DELETE CASCADE
) COMMENT '用户密码历史表';

-- 创建索引
CREATE INDEX idx_user_id ON user_password_history(user_id);
CREATE INDEX idx_create_time ON user_password_history(create_time);

CREATE TABLE sys_role (
id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
role_id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '角色ID',
role_name VARCHAR(50) NOT NULL UNIQUE COMMENT '角色名称',
role_code VARCHAR(50) NOT NULL UNIQUE COMMENT '角色编码',
description VARCHAR(255) COMMENT '角色描述',
status TINYINT DEFAULT 1 COMMENT '状态: 1-正常, 0-禁用',
create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT '角色表';

CREATE TABLE sys_user_role (
user_id BIGINT NOT NULL COMMENT '用户ID',
role_id BIGINT NOT NULL COMMENT '角色ID',
FOREIGN KEY (user_id) REFERENCES sys_user(id) ON DELETE CASCADE,
FOREIGN KEY (role_id) REFERENCES sys_role(id) ON DELETE CASCADE,
UNIQUE KEY uk_user_role (user_id, role_id)
) COMMENT '用户角色关联表';

-- 创建索引
CREATE INDEX idx_user_role_user_id ON sys_user_role(user_id);
CREATE INDEX idx_user_role_role_id ON sys_user_role(role_id);

CREATE TABLE sys_menu (
id BIGINT PRIMARY KEY,
parent_id BIGINT DEFAULT 0,
menu_name VARCHAR(64),
path VARCHAR(128),
perms VARCHAR(128) COMMENT '权限标识，如 system:user:list',
type TINYINT COMMENT '0目录 1菜单 2按钮',
sort INT,
create_time DATETIME
) COMMENT '菜单/权限表';

CREATE TABLE sys_role_menu (
role_id BIGINT NOT NULL COMMENT '角色ID',
menu_id BIGINT NOT NULL COMMENT '菜单ID',
FOREIGN KEY (role_id) REFERENCES sys_role(id) ON DELETE CASCADE,
FOREIGN KEY (menu_id) REFERENCES sys_menu(id) ON DELETE CASCADE,
UNIQUE KEY uk_role_menu (role_id, menu_id)
) COMMENT '角色菜单关联';