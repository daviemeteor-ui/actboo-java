# ACTBOO 阿里云部署指南

## 推荐服务器配置
| 项目 | 推荐 |
|------|------|
| 规格 | 4核8G（ecs.c7.xlarge）|
| 系统 | Alibaba Cloud Linux 3 或 CentOS 7.9 |
| 磁盘 | 系统盘 40GB SSD |
| 带宽 | 5Mbps 按固定带宽 |
| 费用 | 约 ¥180-220/月 |

## 安全组必须开放的端口
| 端口 | 用途 |
|------|------|
| 22   | SSH 登录 |
| 80   | 网站（HTTP）|
| 443  | 网站（HTTPS）|
| 8080 | API 网关 |
| 8081-8086 | 各微服务（可只对内网开放）|

## 部署步骤

### 第一步：本地先构建好 JAR
在你的 Windows 机器上（Maven 已装好后）：
```
actboo-java\scripts\build-only.bat
```
构建完成后 target 目录下会有 7 个 JAR 文件。

### 第二步：把整个 actboo-java 文件夹上传到服务器
```bash
# 方式一：用 scp
scp -r D:\\actboo-java root@你的服务器IP:/opt/actboo-java

# 方式二：用 WinSCP（图形化工具，推荐新手）
# 下载：https://winscp.net  直接拖拽上传
```

### 第三步：服务器上一键启动
```bash
ssh root@你的服务器IP
cd /opt/actboo-java
bash scripts/deploy.sh
```
等待约 2 分钟，全部启动完成。

### 验证部署成功
浏览器访问：http://你的服务器IP
出现 ACTBOO 官网页面 = 部署成功！

## 日常运维命令
```bash
# 查看所有服务状态
bash scripts/ops.sh status

# 查看某个服务的日志
bash scripts/ops.sh logs auth
bash scripts/ops.sh logs gateway

# 重启某个服务
bash scripts/ops.sh restart auth

# 停止所有服务
bash scripts/ops.sh stop

# 启动所有服务
bash scripts/ops.sh start
```

## 固定端口（永不改变）
| 服务 | 端口 | 说明 |
|------|------|------|
| Nginx | 80 / 443 | 用户访问入口 |
| Gateway | 8080 | API 统一入口 |
| Auth | 8081 | 登录注册 |
| User | 8082 | 用户管理 |
| SaaS | 8083 | 广告投放 |
| Content | 8085 | 任务/文章/课程 |
| Finance | 8086 | 钱包/提现 |
| MySQL | 3306 | 数据库 |
| Redis | 6379 | 缓存 |

## 默认账号
| 账号 | 密码 | 角色 |
|------|------|------|
| demo_optimizer | 123456 | 个人优化师 |
| demo_org | 123456 | 优化师组织 |
| superadmin | Actboo@2026 | 超级管理员 |
