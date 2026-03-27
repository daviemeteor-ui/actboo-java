-- ACTBOO Platform Database Schema
-- Encoding: utf8mb4

SET NAMES utf8mb4;
SET time_zone = '+08:00';

-- ── Users ──────────────────────────────────
CREATE TABLE IF NOT EXISTS `user` (
  `id`          BIGINT       NOT NULL AUTO_INCREMENT,
  `username`    VARCHAR(64)  NOT NULL COMMENT '用户名',
  `password`    VARCHAR(255) NOT NULL COMMENT '密码(BCrypt)',
  `phone`       VARCHAR(20)  DEFAULT NULL,
  `email`       VARCHAR(128) DEFAULT NULL,
  `nickname`    VARCHAR(64)  DEFAULT NULL,
  `avatar`      VARCHAR(512) DEFAULT NULL,
  `user_type`   TINYINT      NOT NULL DEFAULT 0 COMMENT '0个人 1组织 2运营 9管理员',
  `status`      TINYINT      NOT NULL DEFAULT 1 COMMENT '1正常 0禁用',
  `openid`      VARCHAR(128) DEFAULT NULL,
  `last_login`  DATETIME     DEFAULT NULL,
  `created_at`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted`     TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_phone` (`phone`),
  KEY `idx_user_type` (`user_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

CREATE TABLE IF NOT EXISTS `user_optimizer` (
  `id`             BIGINT      NOT NULL AUTO_INCREMENT,
  `user_id`        BIGINT      NOT NULL,
  `real_name`      VARCHAR(64) DEFAULT NULL,
  `id_card`        VARCHAR(32) DEFAULT NULL,
  `level`          INT         NOT NULL DEFAULT 1,
  `experience`     INT         NOT NULL DEFAULT 0,
  `wallet_balance` DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  `total_income`   DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  `intro`          TEXT        DEFAULT NULL,
  `created_at`     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`        TINYINT     NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='优化师扩展信息';

CREATE TABLE IF NOT EXISTS `user_organization` (
  `id`            BIGINT      NOT NULL AUTO_INCREMENT,
  `user_id`       BIGINT      NOT NULL,
  `org_name`      VARCHAR(128) NOT NULL DEFAULT '',
  `contact`       VARCHAR(64) DEFAULT NULL,
  `contact_phone` VARCHAR(20) DEFAULT NULL,
  `branch_id`     BIGINT      DEFAULT NULL,
  `status`        TINYINT     NOT NULL DEFAULT 1,
  `created_at`    DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`       TINYINT     NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='优化师组织信息';

CREATE TABLE IF NOT EXISTS `user_org_member` (
  `id`        BIGINT   NOT NULL AUTO_INCREMENT,
  `org_id`    BIGINT   NOT NULL,
  `user_id`   BIGINT   NOT NULL,
  `role`      TINYINT  NOT NULL DEFAULT 0,
  `status`    TINYINT  NOT NULL DEFAULT 1,
  `joined_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`   TINYINT  NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_org_user` (`org_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='组织成员关系';

-- ── Ad ──────────────────────────────────────
CREATE TABLE IF NOT EXISTS `ad_account` (
  `id`           BIGINT      NOT NULL AUTO_INCREMENT,
  `user_id`      BIGINT      NOT NULL,
  `platform`     VARCHAR(32) NOT NULL DEFAULT 'facebook',
  `account_id`   VARCHAR(128) NOT NULL,
  `account_name` VARCHAR(128) DEFAULT NULL,
  `access_token` TEXT        DEFAULT NULL,
  `status`       TINYINT     NOT NULL DEFAULT 1,
  `created_at`   DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`      TINYINT     NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='广告账号';

CREATE TABLE IF NOT EXISTS `ad_material` (
  `id`        BIGINT       NOT NULL AUTO_INCREMENT,
  `user_id`   BIGINT       NOT NULL,
  `org_id`    BIGINT       DEFAULT NULL,
  `name`      VARCHAR(256) NOT NULL,
  `type`      TINYINT      NOT NULL DEFAULT 0 COMMENT '0图片 1视频',
  `url`       VARCHAR(512) DEFAULT NULL,
  `thumb_url` VARCHAR(512) DEFAULT NULL,
  `tags`      TEXT         DEFAULT NULL COMMENT 'JSON数组',
  `created_at` DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`   TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='广告素材';

CREATE TABLE IF NOT EXISTS `ad_campaign` (
  `id`            BIGINT       NOT NULL AUTO_INCREMENT,
  `user_id`       BIGINT       NOT NULL,
  `org_id`        BIGINT       DEFAULT NULL,
  `ad_account_id` BIGINT       NOT NULL,
  `name`          VARCHAR(256) NOT NULL,
  `platform`      VARCHAR(32)  DEFAULT 'facebook',
  `bid_type`      VARCHAR(16)  DEFAULT 'CPC',
  `bid_amount`    DECIMAL(10,2) DEFAULT NULL,
  `budget`        DECIMAL(10,2) DEFAULT NULL,
  `status`        TINYINT      NOT NULL DEFAULT 0 COMMENT '0草稿 1投放 2暂停 3完成',
  `spend`         DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  `impressions`   BIGINT        NOT NULL DEFAULT 0,
  `clicks`        BIGINT        NOT NULL DEFAULT 0,
  `installs`      BIGINT        NOT NULL DEFAULT 0,
  `ctr`           DECIMAL(8,4)  NOT NULL DEFAULT 0.0000,
  `install_rate`  DECIMAL(8,4)  NOT NULL DEFAULT 0.0000,
  `created_at`    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`       TINYINT       NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_account_id` (`ad_account_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='广告活动';

-- ── Content ─────────────────────────────────
CREATE TABLE IF NOT EXISTS `content_article` (
  `id`          BIGINT       NOT NULL AUTO_INCREMENT,
  `title`       VARCHAR(512) NOT NULL,
  `content`     LONGTEXT     DEFAULT NULL,
  `cover`       VARCHAR(512) DEFAULT NULL,
  `type`        TINYINT      NOT NULL DEFAULT 0 COMMENT '0图文 1视频',
  `video_url`   VARCHAR(512) DEFAULT NULL,
  `category`    VARCHAR(32)  DEFAULT '资讯',
  `status`      TINYINT      NOT NULL DEFAULT 0 COMMENT '0草稿 1已发布',
  `view_count`  BIGINT       NOT NULL DEFAULT 0,
  `like_count`  BIGINT       NOT NULL DEFAULT 0,
  `author_id`   BIGINT       DEFAULT NULL,
  `published_at` DATETIME    DEFAULT NULL,
  `created_at`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`     TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章资讯';

CREATE TABLE IF NOT EXISTS `content_course` (
  `id`             BIGINT       NOT NULL AUTO_INCREMENT,
  `title`          VARCHAR(256) NOT NULL,
  `description`    TEXT         DEFAULT NULL,
  `cover`          VARCHAR(512) DEFAULT NULL,
  `price`          DECIMAL(8,2) NOT NULL DEFAULT 0.00,
  `category`       VARCHAR(64)  DEFAULT '广告投放',
  `status`         TINYINT      NOT NULL DEFAULT 0,
  `learn_count`    BIGINT       NOT NULL DEFAULT 0,
  `required_level` INT          NOT NULL DEFAULT 1,
  `author_id`      BIGINT       DEFAULT NULL,
  `published_at`   DATETIME     DEFAULT NULL,
  `created_at`     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`        TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程';

CREATE TABLE IF NOT EXISTS `content_task` (
  `id`             BIGINT       NOT NULL AUTO_INCREMENT,
  `title`          VARCHAR(256) NOT NULL,
  `description`    TEXT         DEFAULT NULL,
  `advertiser`     VARCHAR(128) DEFAULT NULL,
  `reward`         DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  `required_level` INT          NOT NULL DEFAULT 1,
  `quota`          INT          NOT NULL DEFAULT 0 COMMENT '0=不限',
  `accepted_count` INT          NOT NULL DEFAULT 0,
  `status`         TINYINT      NOT NULL DEFAULT 0 COMMENT '0草稿 1进行中 2已截止',
  `deadline`       DATE         DEFAULT NULL,
  `published_at`   DATETIME     DEFAULT NULL,
  `created_at`     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`        TINYINT      NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='代投任务';

CREATE TABLE IF NOT EXISTS `user_task_order` (
  `id`          BIGINT   NOT NULL AUTO_INCREMENT,
  `user_id`     BIGINT   NOT NULL,
  `task_id`     BIGINT   NOT NULL,
  `status`      TINYINT  NOT NULL DEFAULT 0 COMMENT '0进行中 1已完成 2已取消',
  `reward`      DECIMAL(10,2) DEFAULT NULL,
  `proof`       TEXT     DEFAULT NULL,
  `accepted_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `finished_at` DATETIME DEFAULT NULL,
  `deleted`     TINYINT  NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_task` (`user_id`,`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户任务订单';

-- ── Finance ─────────────────────────────────
CREATE TABLE IF NOT EXISTS `wallet_txn` (
  `id`            BIGINT      NOT NULL AUTO_INCREMENT,
  `user_id`       BIGINT      NOT NULL,
  `type`          VARCHAR(32) NOT NULL COMMENT 'task_reward/withdraw/bonus/refund',
  `amount`        DECIMAL(12,2) NOT NULL,
  `balance_after` DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  `ref_id`        BIGINT      DEFAULT NULL,
  `ref_type`      VARCHAR(32) DEFAULT NULL,
  `remark`        VARCHAR(256) DEFAULT NULL,
  `status`        TINYINT     NOT NULL DEFAULT 1,
  `created_at`    DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='钱包流水';

CREATE TABLE IF NOT EXISTS `withdraw_apply` (
  `id`            BIGINT      NOT NULL AUTO_INCREMENT,
  `user_id`       BIGINT      NOT NULL,
  `amount`        DECIMAL(12,2) NOT NULL,
  `method`        VARCHAR(32) NOT NULL DEFAULT 'alipay',
  `account`       VARCHAR(128) DEFAULT NULL,
  `real_name`     VARCHAR(64) DEFAULT NULL,
  `status`        TINYINT     NOT NULL DEFAULT 0 COMMENT '0待审核 1已结算 2已拒绝',
  `reject_reason` VARCHAR(256) DEFAULT NULL,
  `operator_id`   BIGINT      DEFAULT NULL,
  `applied_at`    DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `settled_at`    DATETIME    DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='提现申请';

-- ── Audit ───────────────────────────────────
CREATE TABLE IF NOT EXISTS `user_audit` (
  `id`              BIGINT   NOT NULL AUTO_INCREMENT,
  `user_id`         BIGINT   NOT NULL,
  `real_name`       VARCHAR(64) DEFAULT NULL,
  `id_card`         VARCHAR(32) DEFAULT NULL,
  `work_experience` TEXT     DEFAULT NULL,
  `platform_exp`    TEXT     DEFAULT NULL,
  `status`          TINYINT  NOT NULL DEFAULT 0 COMMENT '0待审核 1通过 2拒绝',
  `reject_reason`   VARCHAR(256) DEFAULT NULL,
  `auditor_id`      BIGINT   DEFAULT NULL,
  `submitted_at`    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `audited_at`      DATETIME DEFAULT NULL,
  `deleted`         TINYINT  NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='优化师资质审核';

CREATE TABLE IF NOT EXISTS `content_banner` (
  `id`        BIGINT      NOT NULL AUTO_INCREMENT,
  `title`     VARCHAR(128) DEFAULT NULL,
  `image_url` VARCHAR(512) NOT NULL,
  `link_type` TINYINT     NOT NULL DEFAULT 0,
  `link_url`  VARCHAR(512) DEFAULT NULL,
  `position`  VARCHAR(64) NOT NULL DEFAULT 'home_top',
  `sort`      INT         NOT NULL DEFAULT 0,
  `status`    TINYINT     NOT NULL DEFAULT 1,
  `created_at` DATETIME   NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`   TINYINT     NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Banner广告位';

CREATE TABLE IF NOT EXISTS `sys_notice` (
  `id`         BIGINT      NOT NULL AUTO_INCREMENT,
  `user_id`    BIGINT      DEFAULT NULL COMMENT 'NULL=全体',
  `title`      VARCHAR(256) NOT NULL,
  `content`    TEXT        DEFAULT NULL,
  `type`       VARCHAR(32) NOT NULL DEFAULT 'system',
  `is_read`    TINYINT     NOT NULL DEFAULT 0,
  `created_at` DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `deleted`    TINYINT     NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统通知';
