CREATE TABLE sys_audit_log (
id BIGINT PRIMARY KEY,
title VARCHAR(255),
user_id BIGINT NOT NULL COMMENT '用户ID',
user_name VARCHAR(64) NOT NULL,
op_content VARCHAR(2000) NOT NULL,
op_module VARCHAR(64) NOT NULL,
op_ip VARCHAR(32) NOT NULL,
op_time TIMESTAMP NOT NULL
) COMMENT '审核日志表';

