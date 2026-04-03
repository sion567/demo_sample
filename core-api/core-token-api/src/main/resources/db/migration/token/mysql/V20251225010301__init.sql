CREATE TABLE `t_token` (
   `id` INT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
   `token` VARCHAR(512) NOT NULL COMMENT '令牌内容',
   `token_type` VARCHAR(32) NOT NULL DEFAULT 'BEARER' COMMENT '令牌类型 BEARER',
   `revoked` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否撤销 0=否,1=是',
   `expired` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否过期 0=否,1=是',
   `user_id` BIGINT NOT NULL COMMENT '用户ID',
   PRIMARY KEY (`id`),
   UNIQUE KEY `uk_token` (`token`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='令牌表';