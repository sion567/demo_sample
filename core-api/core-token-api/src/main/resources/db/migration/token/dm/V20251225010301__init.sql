CREATE TABLE sys_token (
 id INT IDENTITY(1,1) NOT NULL,
 token VARCHAR(512) NOT NULL,
 token_type INT DEFAULT 1 NOT NULL,
 revoked SMALLINT DEFAULT 0 NOT NULL,
 expired SMALLINT DEFAULT 0 NOT NULL,
 user_id BIGINT NOT NULL,
 CONSTRAINT pk_t_token PRIMARY KEY (id),
 CONSTRAINT uk_token UNIQUE (token)
);

-- 表注释
COMMENT ON TABLE sys_token IS '令牌表';

-- 字段注释
COMMENT ON COLUMN sys_token.id IS '主键ID';
COMMENT ON COLUMN sys_token.token IS '令牌内容';
COMMENT ON COLUMN sys_token.token_type IS '令牌类型 BEARER';
COMMENT ON COLUMN sys_token.revoked IS '是否撤销 0=否,1=是';
COMMENT ON COLUMN sys_token.expired IS '是否过期 0=否,1=是';
COMMENT ON COLUMN sys_token.user_id IS '用户ID';