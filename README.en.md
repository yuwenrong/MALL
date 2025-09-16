# Shopping Mall Backend Management System

This is a mall backend management system based on Spring Boot, providing functionalities such as product management, order management, user management, category management, and more. The system utilizes a modern technology stack and is suitable for building scalable e-commerce platforms.

## Project Structure

The project adopts a modular design and mainly includes the following modules:

- **ywr-service**: Business logic layer, containing core service interfaces and their implementations.
- **ywr-web**: Web layer, containing controllers, configuration classes, and data transfer objects (DTOs).
- **ywr-start**: Startup module, containing the Spring Boot startup class.

## Features

- **Product Management**: Supports adding, deleting, modifying, and querying products, filtering by category and status, batch operations, and more.
- **Order Management**: Supports creating, updating, deleting, changing the status of orders, querying by user and time range, and more.
- **User Management**: Supports user registration, login, updating information, password reset, querying by role and username, and more.
- **Category Management**: Supports adding, deleting, modifying, and querying product categories, filtering by parent category and level, status management, and more.
- **Pagination Support**: All major entities support paginated queries, facilitating the handling of large datasets.
- **Status Management**: Supports enabling/disabling status control for products, orders, users, and categories.
- **Security**: Integrated with Spring Security to provide authentication and authorization features.
- **API Documentation**: Uses Swagger to generate RESTful API documentation, facilitating front-end and back-end collaboration.

## Technology Stack

- **Spring Boot**: Used for rapid microservice construction.
- **Spring Data JPA**: Used for database operations and entity management.
- **Spring Security**: Used for user authentication and permission control.
- **Swagger**: Used for generating and displaying API documentation.
- **Lombok**: Simplifies Java Bean writing.
- **BCryptPasswordEncoder**: Used for user password encryption.
- **MySQL** (or other relational database): Used as persistent storage.

## How to Run

### Prerequisites

- Java 11 or higher
- Maven 3.x
- MySQL 5.7 or higher (or a compatible database)
- Node.js (optional, for frontend)

### Configuration Steps

1. **Clone the Project**

   ```bash
   git clone https://gitee.com/yuwenrong000/mall.git
   cd mall
   ```

2. **Configure the Database**

   Modify the database connection information in the `ywr-start/src/main/resources/application.yml` file:

   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/mall?useUnicode=true&amp;characterEncoding=utf-8&amp;serverTimezone=Asia/Shanghai
       username: your_username
       password: your_password
       driver-class-name: com.mysql.cj.jdbc.Driver
   ```

3. **Initialize the Database**

   Ensure that the `mall` database has been created in your database system and that tables are automatically created based on the entity class structures (Spring Boot JPA supports automatic table creation).

4. **Build the Project**

   ```bash
   mvn clean install
   ```

5. **Run the Project**

   ```bash
   cd ywr-start
   mvn spring-boot:run
   ```

6. **Access the API Documentation**

   After successfully starting the application, visit the following URL to view the API documentation:

   ```
   http://localhost:8080/swagger-ui.html
   ```

## Usage Instructions

- **User Registration**: Register a new user via the `/api/auth/register` endpoint.
- **User Login**: Log in via the `/api/auth/login` endpoint to obtain an access token.
- **Product Management**: Perform product CRUD operations via the `/api/products` endpoint.
- **Order Management**: Create, update, and query orders via the `/api/orders` endpoint.
- **Category Management**: Manage product categories via the `/api/categories` endpoint.

## Contribution Guidelines

Code contributions and project improvements are welcome. Please follow these steps:

1. Fork the project repository.
2. Create a new branch (`git checkout -b feature/new-feature`).
3. Commit your changes (`git commit -am 'Add some feature'`).
4. Push the branch (`git push origin feature/new-feature`).
5. Create a Pull Request.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.