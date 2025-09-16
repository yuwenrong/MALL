# 购物商城后端管理系统

## 项目结构
1. **实体层（Entity）**：
   - BaseEntity：基础实体类，包含通用字段
   - Product：商品实体
   - Category：分类实体
   - Order：订单实体
   - OrderItem：订单项实体
   - User：用户实体

2. **数据访问层（Repository）**：
   - ProductRepository：商品数据访问接口
   - CategoryRepository：分类数据访问接口
   - OrderRepository：订单数据访问接口
   - OrderItemRepository：订单项数据访问接口
   - UserRepository：用户数据访问接口

3. **服务层（Service）**：
   - ProductService/Impl：商品服务接口及实现
   - CategoryService/Impl：分类服务接口及实现
   - OrderService/Impl：订单服务接口及实现
   - UserService/Impl：用户服务接口及实现

4. **控制器层（Controller）**：
   - AuthController：认证控制器
   - ProductController：商品控制器
   - CategoryController：分类控制器
   - OrderController：订单控制器
   - UserController：用户控制器

5. **配置类**：
   - SecurityConfig：Spring Security配置
   - SwaggerConfig：Swagger API文档配置
   - JpaConfig：JPA配置

6. **通用类**：
   - Result：通用响应结果类
   - PageParam：分页参数类
   - PageResult：分页结果类

7. **配置文件**：
   - application.yml：主配置文件
   - application-dev.yml：开发环境配置
   - application-prod.yml：生产环境配置

## 功能特点
1. **用户管理**：注册、登录、权限控制
2. **商品管理**：添加、修改、删除、查询商品
3. **分类管理**：添加、修改、删除、查询分类
4. **订单管理**：创建订单、查询订单、订单状态管理
5. **安全认证**：基于Spring Security的认证和授权

## 技术栈
- Spring Boot 2.6.13
- Spring Data JPA
- Spring Security
- MySQL/H2数据库
- Swagger API文档
- Lombok

## 如何运行
1. 确保已安装JDK 8或以上版本
2. 确保已安装Maven
3. 确保已安装MySQL数据库（或使用H2内存数据库）
4. 修改application.yml中的数据库连接信息
5. 在项目根目录执行：`mvn clean install`
6. 在项目根目录执行：`mvn spring-boot:run -pl ywr-start`
7. 访问：http://localhost:8080/swagger-ui.html 查看API文档