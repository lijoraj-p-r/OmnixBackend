
# 🚀 Omnix Backend

**Omnix** is a high-performance, scalable marketplace backend built with **Spring Boot 4.0**. It serves as the engine for a seamless shopping experience, connecting buyers and sellers through a robust RESTful API.

## 🌟 Key Features

* **Secure Authentication:** Stateless JWT-based authentication using `io.jsonwebtoken`.
* **Data Persistence:** Robust relational mapping with **Spring Data JPA** and **MySQL**.
* **Scalable Architecture:** Built on the latest Spring Boot 4.x framework for maximum efficiency.
* **Developer Friendly:** Includes `spring-boot-devtools` for hot-reloading and rapid development.
* **RESTful Design:** Clean API endpoints for product management, user profiles, and marketplace transactions.

---

## 🛠 Tech Stack

| Technology | Purpose |
| --- | --- |
| **Java 17** | Core Language |
| **Spring Boot 4.0.2** | Application Framework |
| **Spring Data JPA** | ORM / Database Interaction |
| **MySQL** | Production Database |
| **JJWT** | JSON Web Token Security |
| **Maven** | Dependency Management |

---

## 🏗 System Architecture

The project follows a standard layered architecture to ensure separation of concerns:

1. **Controller Layer:** Handles HTTP requests and maps them to service methods.
2. **Service Layer:** Contains business logic (e.g., calculating discounts, validating stock).
3. **Repository Layer:** Interacts with the MySQL database via Spring Data JPA.
4. **Security Layer:** Manages password hashing and JWT validation filters.

---

## 🚀 Getting Started

### Prerequisites

* **JDK 17** or higher
* **Maven 3.8+**
* **MySQL Server** (Running on port 3306)

### Installation

1. **Clone the repository:**
```bash
git clone https://github.com/your-username/omnix-backend.git
cd omnix-backend

```


2. **Configure the Database:**
Open `src/main/resources/application.properties` and update your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/omnix_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

```


3. **Build and Run:**
```bash
mvn clean install
mvn spring-boot:run

```



---

## 🔐 Security Overview

Omnix uses **BCrypt** for password hashing and **JWT** for authorization. Every request to a protected endpoint must include an `Authorization` header:

`Authorization: Bearer <your_jwt_token>`

---

## 🛣 API Roadmap

* [ ] **Auth:** Register, Login, Logout.
* [ ] **Products:** CRUD operations, Category filtering, Search.
* [ ] **Cart:** Add/Remove items, persist cart state.
* [ ] **Orders:** Checkout logic and order history.
* [ ] **Payments:** Integration with Stripe or PayPal (Coming Soon).

---

## 🤝 Contributing

Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request
