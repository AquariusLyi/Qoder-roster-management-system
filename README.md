# 花名册管理系统

一个基于前后端分离架构的人员信息管理平台。

## 技术栈

- **后端**: Java + Spring Boot + MyBatis
- **前端**: Vue.js + Element UI
- **数据库**: MySQL

## 项目结构

```
roster-system/
├── backend/          # Spring Boot后端项目
├── frontend/         # Vue.js前端项目
├── database/         # 数据库脚本
├── docs/            # 项目文档
└── README.md        # 项目说明
```

## 快速开始

### 环境要求

- JDK 8+
- Maven 3.6+
- Node.js 14+
- MySQL 8.0+

### 启动步骤

1. **数据库初始化**
   ```bash
   # 执行数据库脚本
   mysql -u root -p < database/init.sql
   ```

2. **启动后端服务**
   ```bash
   cd backend
   mvn spring-boot:run
   ```

3. **启动前端服务**
   ```bash
   cd frontend
   npm install
   npm run serve
   ```

4. **访问系统**
   - 前端地址: http://localhost:8080
   - 后端API: http://localhost:8080/api

## 功能特性

- 人员信息管理（增删改查）
- 部门管理
- 数据导入导出
- 分页查询
- 搜索功能

## 贡献

欢迎提交Issue和Pull Request。

## 许可证

MIT License