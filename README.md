# spring-vue-starter

> Spring Boot 3 + Vue 3 全栈脚手架：JWT 鉴权、统一响应、全局异常、Docker Compose 一键部署，开箱即用。

![预览](docs/preview.svg)

![CI](https://github.com/yizhao19/spring-vue-starter/actions/workflows/main.yml/badge.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-6db33f?style=flat-square)
![Vue](https://img.shields.io/badge/Vue-3.5-42b883?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)

## 业务场景

**问题**：每个新业务系统都要重搭登录鉴权、权限、统一响应、部署，重复劳动且容易漏掉安全细节，上线周期被基础设施拖住。

**方案**：Spring Boot 3 + Vue 3 开箱脚手架：JWT 鉴权、RBAC 角色权限与前端动态菜单、MyBatis-Plus + MySQL 用户模块、统一响应与全局异常、OpenAPI 文档、Docker Compose 一键部署（含 MySQL）。

**效果**：克隆后改业务代码即可开发；演示账号与数据库账号开关切换；CI 同时验证后端测试与前端构建，E2E 脚本冒烟登录链路。

## 为什么需要它

每个全栈项目都要重复搭一遍：登录鉴权、统一响应格式、异常处理、前端请求拦截、路由守卫、容器化部署。
这个脚手架把这条链路完整打通并验证，你只需要往里面填业务。

```
Vue 3 路由守卫 → Pinia 状态 → Axios 拦截器（带 Token / 统一解包）
    → Nginx 转发 → Spring Security JWT 鉴权 → 统一 ApiResponse
```

## 核心能力

| 能力 | 说明 |
|---|---|
| JWT 鉴权 | 无状态登录，零额外依赖的 HS256 实现，接口预留替换 jjwt |
| 统一响应 | 后端 `{ code, message, data }`，前端拦截器统一解包与报错 |
| 全局异常 | 参数校验与业务异常统一转换，堆栈不直出 |
| 前端守卫 | 未登录跳登录页，401/403 自动清 Token |
| 一键部署 | Docker Compose 同时起前后端，Nginx 转发 API |

## 快速开始

```bash
# 方式一：Docker Compose 一键启动（推荐）
docker compose up --build
# 打开 http://localhost ，演示账号 admin / admin123

# 方式二：本地开发
cd backend && mvn spring-boot:run        # 后端 http://localhost:8080
cd frontend && npm install && npm run dev # 前端 http://localhost:5173
```

## 项目结构

```
backend/    Spring Boot 3（Java 17）：auth / common / config / health
frontend/   Vue 3 + Vite + Element Plus + Pinia：api / router / stores / views
docker-compose.yml
```

## 路线图

- [x] JWT 鉴权、统一响应、全局异常、路由守卫、Docker 部署
- [x] MyBatis-Plus + MySQL 用户模块（替换演示账号）
- [x] RBAC 权限模型与菜单动态路由
- [x] 接口文档（OpenAPI）与 E2E 测试

## License

[MIT](LICENSE)
