<<<<<<< HEAD
# ACTBOO Platform - Java Spring Boot 微服务后端

## 技术栈
- Java 17 + Spring Boot 3.2 + Spring Cloud Gateway
- MyBatis-Plus 3.5 + MySQL 8.0
- Redis 7 (JWT黑名单 + 缓存)
- JWT (jjwt 0.12) + BCrypt
- Knife4j / Swagger3 API文档
- Docker Compose

## 模块结构

| 模块 | 端口 | 说明 |
|------|------|------|
| actboo-gateway  | 8080 | API网关（鉴权+路由） |
| actboo-auth     | 8081 | 登录/注册/Token管理 |
| actboo-user     | 8082 | 用户资料/组织成员 |
| actboo-saas     | 8083 | 广告账号/素材/活动 |
| actboo-admin    | 8084 | OMS运营后台（待开发） |
| actboo-content  | 8085 | 文章/课程/任务 |
| actboo-finance  | 8086 | 钱包/提现/结算 |
| actboo-common   | -    | 公共工具类 |

## 快速启动

### 环境要求
- Java 17+
- Maven 3.8+
- Docker Desktop

### Windows 一键启动
```bat
scripts\start-all.bat
```

### Mac/Linux
```bash
chmod +x scripts/start-all.sh
./scripts/start-all.sh
```

### 手动启动
```bash
# 1. 启动基础服务
cd docker && docker-compose up -d mysql redis

# 2. 构建
mvn clean package -DskipTests

# 3. 按顺序启动
java -jar actboo-gateway/target/actboo-gateway-1.0.0.jar
java -jar actboo-auth/target/actboo-auth-1.0.0.jar
java -jar actboo-user/target/actboo-user-1.0.0.jar
java -jar actboo-saas/target/actboo-saas-1.0.0.jar
java -jar actboo-content/target/actboo-content-1.0.0.jar
java -jar actboo-finance/target/actboo-finance-1.0.0.jar
```

## API 文档
- Gateway入口: http://localhost:8080
- Auth API文档: http://localhost:8081/doc.html
- 完整文档汇总: http://localhost:8080/doc.html

## 默认账号
| 账号 | 密码 | 角色 |
|------|------|------|
| superadmin | Actboo@2026 | 超级管理员 |
| demo_optimizer | 123456 | 个人优化师 |
| demo_org | 123456 | 优化师组织 |

## 前端对接
前端 `server.py` Python演示版继续可用（端口3000）。
Java后端启动后，前端 HTML 可将 API 请求指向 `http://localhost:8080`。
=======
# actboo-java
actboo-saas 
>>>>>>> 9d4a5df9fe112136fcf71b2daa9407c2b279de4f
