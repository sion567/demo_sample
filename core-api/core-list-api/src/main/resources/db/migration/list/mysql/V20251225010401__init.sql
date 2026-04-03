CREATE TABLE sys_black_white_list (
id BIGINT PRIMARY KEY,
type VARCHAR(32) NOT NULL COMMENT '类型：IP、USER、ACCOUNT、API、DEVICE',
value VARCHAR(255) NOT NULL COMMENT '值：IP地址、用户名、接口路径、设备号',
list_type TINYINT NOT NULL COMMENT '1=白名单 2=黑名单',
status TINYINT DEFAULT 1 COMMENT '0禁用 1启用',
remark VARCHAR(512),
create_by VARCHAR(64),
create_time DATETIME,
update_by VARCHAR(64),
update_time DATETIME,
UNIQUE KEY uk_type_value (type, value)
) COMMENT '黑白名单配置表';