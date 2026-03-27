-- Seed data for ACTBOO Platform
SET NAMES utf8mb4;

-- Default admin account (password: Actboo@2026)
INSERT IGNORE INTO `user` (username, password, nickname, user_type, status)
VALUES ('superadmin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '超级管理员', 9, 1);

-- Demo optimizer (password: 123456)
INSERT IGNORE INTO `user` (username, password, nickname, user_type, status, phone)
VALUES ('demo_optimizer', '$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNWX1rYfBqE6sRlAfFy', '示例优化师', 0, 1, '13800000001');

-- Demo org (password: 123456)
INSERT IGNORE INTO `user` (username, password, nickname, user_type, status, phone)
VALUES ('demo_org', '$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNWX1rYfBqE6sRlAfFy', '示例广告组织', 1, 1, '13900000001');

-- Optimizer profile
INSERT IGNORE INTO `user_optimizer` (user_id, level, experience, wallet_balance, total_income)
SELECT id, 3, 520, 2680.00, 15800.00 FROM `user` WHERE username='demo_optimizer';

-- Org profile
INSERT IGNORE INTO `user_organization` (user_id, org_name, contact, contact_phone)
SELECT id, '示例广告优化团队', '张经理', '13900000001' FROM `user` WHERE username='demo_org';

-- Demo ad accounts
INSERT IGNORE INTO `ad_account` (user_id, platform, account_id, account_name, status)
SELECT id, 'facebook', 'act_123456789', 'Demo FB Account 1', 1 FROM `user` WHERE username='demo_optimizer';

INSERT IGNORE INTO `ad_account` (user_id, platform, account_id, account_name, status)
SELECT id, 'google', 'ads_987654321', 'Demo Google Ads', 1 FROM `user` WHERE username='demo_optimizer';

-- Demo tasks
INSERT IGNORE INTO `content_task` (title, description, advertiser, reward, required_level, quota, accepted_count, status, published_at)
VALUES
  ('Facebook信息流广告代投-游戏行业', '负责某手游产品Facebook信息流广告投放，要求有出海游戏投放经验', 'XX游戏有限公司', 2000.00, 2, 5, 2, 1, NOW()),
  ('Google UAC广告代投', '负责App推广Google UAC广告，优化安装成本至目标CPI', 'YY应用科技', 1500.00, 1, 10, 3, 1, NOW()),
  ('TikTok广告投放专员', '负责TikTok For Business信息流广告，视频广告素材投放', 'ZZ跨境电商', 2500.00, 3, 3, 1, 1, NOW());

-- Welcome notice
INSERT IGNORE INTO `sys_notice` (user_id, title, content, type)
VALUES (NULL, '欢迎加入ACTBOO优化师平台', '感谢您的注册！开始您的广告代投之旅，完成任务赚取丰厚酬劳。', 'system');

INSERT IGNORE INTO `sys_notice` (user_id, title, content, type)
VALUES (NULL, '平台使用指南', '1. 绑定广告账号 2. 浏览代投任务 3. 接单完成获得酬劳 4. 申请提现到账。', 'announce');
