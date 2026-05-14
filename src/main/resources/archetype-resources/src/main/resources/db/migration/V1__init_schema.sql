-- =====================================================
-- ${artifactId} — 初始化建表脚本 V1
-- 创建核心业务表及索引
-- =====================================================

-- 示例：在此处添加建表语句
-- 每张表必须包含基础字段：id, created_at, updated_at, is_deleted
-- 表名、字段名统一使用 lower_snake_case

-- CREATE TABLE IF NOT EXISTS `user` (
--     `id`          BIGINT       NOT NULL COMMENT '主键 (雪花算法)',
--     `name`        VARCHAR(64)  NOT NULL COMMENT '用户名',
--     `email`       VARCHAR(128) NOT NULL COMMENT '邮箱',
--     `created_at`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
--     `updated_at`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
--     `is_deleted`  TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0-正常, 1-已删除',
--     PRIMARY KEY (`id`),
--     UNIQUE INDEX `uk_email` (`email`),
--     INDEX `idx_created_at` (`created_at`) COMMENT '按创建时间排序查询优化'
-- ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';
