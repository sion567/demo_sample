-- ==============================
-- 系统用户表
-- ==============================
CREATE TABLE sys_user (
  id BIGINT IDENTITY(1,1) NOT NULL,
  user_card VARCHAR(50) NOT NULL,
  user_name VARCHAR(50) NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  salt VARCHAR(64) NOT NULL,
  email VARCHAR(100),
  phone VARCHAR(20),
  real_name VARCHAR(50),
  status TINYINT DEFAULT 1,
  create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  last_login_time TIMESTAMP NULL,
  login_failure_count INT DEFAULT 0,
  account_locked_until TIMESTAMP NULL,
  PRIMARY KEY (id),
  UNIQUE (user_name)
);
COMMENT ON TABLE sys_user IS '系统用户表';
COMMENT ON COLUMN sys_user.id IS '主键ID';
COMMENT ON COLUMN sys_user.user_card IS '用户ID';
COMMENT ON COLUMN sys_user.user_name IS '用户名';
COMMENT ON COLUMN sys_user.password_hash IS '密码哈希值';
COMMENT ON COLUMN sys_user.salt IS '密码盐值';
COMMENT ON COLUMN sys_user.email IS '邮箱';
COMMENT ON COLUMN sys_user.phone IS '手机号';
COMMENT ON COLUMN sys_user.real_name IS '真实姓名';
COMMENT ON COLUMN sys_user.status IS '用户状态 0-禁用 1-正常';
COMMENT ON COLUMN sys_user.create_time IS '创建时间';
COMMENT ON COLUMN sys_user.update_time IS '更新时间';
COMMENT ON COLUMN sys_user.last_login_time IS '最后登录时间';
COMMENT ON COLUMN sys_user.login_failure_count IS '登录失败次数';
COMMENT ON COLUMN sys_user.account_locked_until IS '账户锁定截止时间';

CREATE INDEX idx_username ON sys_user(user_name);
CREATE INDEX idx_email ON sys_user(email);
CREATE INDEX idx_phone ON sys_user(phone);

-- ==============================
-- 用户密码历史表
-- ==============================
CREATE TABLE sys_user_password_history (
   id BIGINT IDENTITY(1,1) NOT NULL,
   user_id BIGINT NOT NULL,
   password_hash VARCHAR(255) NOT NULL,
   salt VARCHAR(64) NOT NULL,
   create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   PRIMARY KEY (id)
);
COMMENT ON TABLE sys_user_password_history IS '用户密码历史表';
COMMENT ON COLUMN sys_user_password_history.id IS '主键ID';
COMMENT ON COLUMN sys_user_password_history.user_id IS '用户ID';
COMMENT ON COLUMN sys_user_password_history.password_hash IS '历史密码哈希值';
COMMENT ON COLUMN sys_user_password_history.salt IS '历史密码盐值';
COMMENT ON COLUMN sys_user_password_history.create_time IS '创建时间';
CREATE INDEX idx_user_id ON sys_user_password_history(user_id);
CREATE INDEX idx_create_time ON sys_user_password_history(create_time);

-- ==============================
-- 角色表
-- ==============================
CREATE TABLE sys_role (
  id BIGINT IDENTITY(1,1) NOT NULL,
  role_name VARCHAR(50) NOT NULL,
  role_code VARCHAR(50) NOT NULL,
  description VARCHAR(255),
  status TINYINT DEFAULT 1,
  create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE (role_name),
  UNIQUE (role_code)
);
COMMENT ON TABLE sys_role IS '角色表';
COMMENT ON COLUMN sys_role.id IS '主键ID';
COMMENT ON COLUMN sys_role.role_name IS '角色名称';
COMMENT ON COLUMN sys_role.role_code IS '角色编码';
COMMENT ON COLUMN sys_role.description IS '角色描述';
COMMENT ON COLUMN sys_role.status IS '状态: 1-正常, 0-禁用';
COMMENT ON COLUMN sys_role.create_time IS '创建时间';
COMMENT ON COLUMN sys_role.update_time IS '更新时间';

-- ==============================
-- 用户角色关联表（独立ID + 唯一约束）
-- ==============================
CREATE TABLE sys_user_role (
   id BIGINT IDENTITY(1,1) NOT NULL,
   user_id BIGINT NOT NULL,
   role_id BIGINT NOT NULL,
   create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   PRIMARY KEY (id),
   UNIQUE (user_id, role_id)
);
COMMENT ON TABLE sys_user_role IS '用户角色关联表';
COMMENT ON COLUMN sys_user_role.user_id IS '用户ID';
COMMENT ON COLUMN sys_user_role.role_id IS '角色ID';
CREATE INDEX idx_user_id ON sys_user_role(user_id);
CREATE INDEX idx_role_id ON sys_user_role(role_id);

-- ==============================
-- 菜单权限表
-- ==============================
CREATE TABLE sys_menu (
  id BIGINT NOT NULL,
  parent_id BIGINT DEFAULT 0,
  menu_name VARCHAR(64),
  path VARCHAR(128),
  perms VARCHAR(128),
  type TINYINT,
  sort INT,
  create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id)
);
COMMENT ON TABLE sys_menu IS '菜单权限表';
COMMENT ON COLUMN sys_menu.id IS '主键ID';
COMMENT ON COLUMN sys_menu.parent_id IS '父菜单ID';
COMMENT ON COLUMN sys_menu.menu_name IS '菜单名称';
COMMENT ON COLUMN sys_menu.path IS '路由路径';
COMMENT ON COLUMN sys_menu.perms IS '权限标识，如 system:user:list';
COMMENT ON COLUMN sys_menu.type IS '0目录 1菜单 2按钮';
COMMENT ON COLUMN sys_menu.sort IS '排序号';
COMMENT ON COLUMN sys_menu.create_time IS '创建时间';


-- ==============================
-- 角色菜单关联表（独立ID + 唯一约束）
-- ==============================
CREATE TABLE sys_role_menu (
   id BIGINT IDENTITY(1,1) NOT NULL,
   role_id BIGINT NOT NULL,
   menu_id BIGINT NOT NULL,
   create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   PRIMARY KEY (id),
   UNIQUE (role_id, menu_id)
);
COMMENT ON TABLE sys_role_menu IS '角色菜单关联表';
COMMENT ON COLUMN sys_role_menu.role_id IS '角色ID';
COMMENT ON COLUMN sys_role_menu.menu_id IS '菜单ID';
CREATE INDEX idx_role_id ON sys_role_menu(role_id);
CREATE INDEX idx_menu_id ON sys_role_menu(menu_id);