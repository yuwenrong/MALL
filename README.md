# 购物商城后端管理系统

这是一个基于 Spring Boot 的商城后端管理系统，提供了商品管理、订单管理、用户管理、分类管理等功能。系统使用了现代化的开发技术栈，适合用于构建可扩展的电子商务平台。

## 项目结构

本项目采用模块化设计，主要包含以下模块：

- **ywr-service**：业务逻辑层，包含核心服务接口及其实现。
- **ywr-web**：Web 层，包含控制器、配置类和数据传输对象（DTO）。
- **ywr-start**：启动模块，包含 Spring Boot 启动类。

## 功能特点

- **商品管理**：支持商品的增删改查、按分类和状态筛选、批量操作等。
- **订单管理**：支持订单创建、更新、删除、状态变更、按用户和时间范围查询等。
- **用户管理**：支持用户注册、登录、信息更新、密码重置、按角色和用户名查询等。
- **分类管理**：支持商品分类的增删改查、按父分类和层级筛选、状态管理等。
- **分页支持**：所有主要实体都支持分页查询，便于处理大量数据。
- **状态管理**：支持启用/禁用商品、订单、用户和分类的状态控制。
- **安全性**：集成 Spring Security，提供认证和授权功能。
- **API 文档**：使用 Swagger 生成 RESTful API 文档，便于前后端协作。

## 技术栈

- **Spring Boot**：用于快速构建微服务。
- **Spring Data JPA**：用于数据库操作和实体管理。
- **Spring Security**：用于用户认证和权限控制。
- **Swagger**：用于生成和展示 API 文档。
- **Lombok**：简化 Java Bean 的编写。
- **BCryptPasswordEncoder**：用于用户密码加密。
- **MySQL**（或其他关系型数据库）：作为持久化存储。

## 如何运行

### 环境要求

- Java 11 或更高版本
- Maven 3.x
- MySQL 5.7 或更高版本（或其他兼容的数据库）
- Node.js（可选，用于前端）

### 配置步骤

1. **克隆项目**

   ```bash
   git clone https://gitee.com/yuwenrong000/mall.git
   cd mall
   ```

2. **配置数据库**

   修改 `ywr-start/src/main/resources/application.yml` 文件中的数据库连接信息：

   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/mall?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
       username: your_username
       password: your_password
       driver-class-name: com.mysql.cj.jdbc.Driver
   ```

3. **初始化数据库**

   确保数据库中已创建 `mall` 数据库，并根据实体类结构自动创建表（Spring Boot JPA 支持自动建表）。

4. **构建项目**

   ```bash
   mvn clean install
   ```

5. **启动项目**

   ```bash
   cd ywr-start
   mvn spring-boot:run
   ```

6. **访问 API 文档**

   启动成功后，访问以下地址查看 API 文档：

   ```
   http://localhost:8080/swagger-ui.html
   ```

## 使用说明

- **用户注册**：通过 `/api/auth/register` 接口注册新用户。
- **用户登录**：通过 `/api/auth/login` 接口进行登录，获取访问令牌。
- **商品管理**：通过 `/api/products` 接口进行商品的增删改查。
- **订单管理**：通过 `/api/orders` 接口进行订单的创建、更新和查询。
- **分类管理**：通过 `/api/categories` 接口进行商品分类的管理。

## 贡献指南

欢迎贡献代码和改进项目。请遵循以下步骤：

1. Fork 项目仓库。
2. 创建新分支 (`git checkout -b feature/new-feature`)。
3. 提交更改 (`git commit -am 'Add some feature'`)。
4. 推送分支 (`git push origin feature/new-feature`)。
5. 创建 Pull Request。

## 许可证

本项目采用 MIT 许可证。详见 [LICENSE](LICENSE) 文件。