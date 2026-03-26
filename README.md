# 🧠 Task Manager API (Spring Boot + JWT)

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-3.8-red)
![License](https://img.shields.io/badge/License-MIT-yellow)

A production-ready, secure, and scalable backend application for task management. Built with **Spring Boot**, this API provides stateless authentication using **JWT**, role-based access control, and a full suite of RESTful endpoints for task manipulation.

---

## 🚀 Core Features

-   🔐 **Stateless JWT Authentication:** Secure endpoints using JSON Web Tokens.
-   👥 **Role-Based Authorization:** Differentiated access levels for `USER` and `ADMIN` roles.
-   📦 **Full CRUD Operations:** Create, Read, Update, and Delete tasks.
-   🔍 **Advanced Search & Filtering:** Search tasks by title or filter by priority and status.
-   📄 **Pagination & Sorting:** Efficiently browse large datasets using paginated and sorted results.
-   ✅ **DTO-Based Architecture:** Clean separation of concerns between the API layer and the data layer.
-   ⚠️ **Global Exception Handling:** Centralized and consistent error responses.
-   🛡️ **Input Validation:** Robust validation of incoming requests using Jakarta Validation.
-   📖 **API Documentation:** Integrated Swagger/OpenAPI for easy endpoint testing and discovery.

---

## 🏗️ Tech Stack

| Category      | Technology                                    |
| :------------ | :-------------------------------------------- |
| **Backend**   | Spring Boot, Spring MVC, Spring Data JPA      |
| **Security**  | Spring Security, JSON Web Tokens (JWT)        |
| **Database**  | MySQL (or any other relational DB)            |
| **Build**     | Maven                                         |
| **Utilities** | Lombok, Jakarta Validation API, ModelMapper   |

---

## 🏁 Getting Started

Follow these instructions to get a copy of the project up and running on your local machine for development and testing.

### Prerequisites

-   **Java JDK 17** or later
-   **Maven 3.8** or later
-   **MySQL Server** or another relational database

### Installation & Setup

1.  **Clone the repository:**
    ```sh
    git clone https://github.com/TEJASTHAKARE03/Task-Manager.git
    cd Task-Manager
    ```

2.  **Configure the application:**
    Open `src/main/resources/application.properties` and update the database connection and JWT secret:
    ```properties
    # Database Configuration
    spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
    spring.datasource.username=your_db_username
    spring.datasource.password=your_db_password

    # JPA/Hibernate Configuration
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true

    # JWT Secret Key
    jwt.secret=your-super-secret-key-that-is-at-least-256-bits-long
    ```

3.  **Build and run the application:**
    ```sh
    mvn spring-boot:run
    ```
    The application will start on `http://localhost:8080`.

---

## 📖 API Endpoints

The base URL is `http://localhost:8080`. All protected endpoints require a `Bearer` token in the `Authorization` header.

### Authentication (`/auth`)

| Method | Endpoint         | Description                   | Access |
| :----- | :--------------- | :---------------------------- | :----- |
| `POST` | `/auth/register` | Register a new user.          | Public |
| `POST` | `/auth/login`    | Authenticate and receive JWT. | Public |

### Tasks (`/tasks`)

| Method   | Endpoint         | Description                                | Access      |
| :------- | :--------------- | :----------------------------------------- | :---------- |
| `POST`   | `/tasks`         | Create a new task.                         | `USER`      |
| `GET`    | `/tasks`         | Get all tasks with pagination and sorting. | `USER`      |
| `GET`    | `/tasks/{id}`    | Get a single task by its ID.               | `USER`      |
| `PUT`    | `/tasks/{id}`    | Update an existing task.                   | `USER`      |
| `DELETE` | `/tasks/{id}`    | Delete a task.                             | `ADMIN`     |
| `GET`    | `/tasks/search`  | Search tasks by title.                     | `USER`      |
| `GET`    | `/tasks/filter`  | Filter tasks by priority and status.       | `USER`      |

---

## 📂 Project Structure

```
src
└── main
    ├── java
    │   └── org
    │       └── example
    │           ├── config           # Spring Security, OpenAPI configs
    │           ├── controller       # REST API controllers
    │           ├── dto              # Data Transfer Objects
    │           ├── entity           # JPA entity classes
    │           ├── exceptionhandler # Global exception handling
    │           ├── mapper           # DTO-Entity mapping logic
    │           ├── repository       # Spring Data JPA repositories
    │           ├── security         # JWT utility and filter
    │           └── services         # Business logic layer
    └── resources
        └── application.properties   # Application configuration
```

---

## 🤝 Contributing

Contributions are welcome! Please feel free to open an issue or submit a pull request.

1.  Fork the Project
2.  Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3.  Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4.  Push to the Branch (`git push origin feature/AmazingFeature`)
5.  Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License. See the `LICENSE` file for details.
