# 💰 Personal Finance Tracker

A full-stack, beginner-friendly **Personal Finance Tracker** built with **Spring Boot 3**, **Spring Data MongoDB**, **Spring Security**, and a responsive **HTML5/CSS3/Vanilla JavaScript** frontend.

This application allows registered users to securely log incomes and expenses, classify spending by category, edit/delete past transactions, and view real-time net balance summaries.

---

## 🌟 Key Features

- **🔐 Secure User Registration & Authentication:**
  - Password encoding using **BCrypt Hashing with Random Salting**.
  - HTTP Basic Authentication managed by **Spring Security**.
  - Custom `AuthenticationEntryPoint` to suppress annoying native browser popups on login failure.

- **🔒 Strict Multi-User Data Security:**
  - User isolation enforced at the repository/service layer (`findByUsername`, `findByIdAndUsername`).
  - Users can **only view, edit, or delete their own financial records**.

- **💳 Income & Expense Management (CRUD):**
  - Track incomes (Salary, Freelancing, Scholarship, etc.) and expenses (Food, Transport, Bills, Shopping, etc.).
  - Interactive **Edit Modal UI** allowing users to update transaction details in real time.
  - Quick transaction deletion with confirmation prompts.

- **📊 Dynamic Summary Dashboard:**
  - Real-time calculation of **Total Income**, **Total Expenses**, and **Net Balance** (`Balance = Total Income - Total Expenses`).
  - Recent transaction history table with color-coded type badges (`INCOME` / `EXPENSE`).

- **⚠️ Robust Error Handling & Validation:**
  - Global Exception Handling using `@RestControllerAdvice`.
  - Input payload validation (`@NotBlank`, `@Positive`, `@Email`) returning clean, structured JSON error responses.

---

## 🛠️ Technology Stack

### Backend
- **Java 17 (LTS)**
- **Spring Boot 3.2.5**
- **Spring Web** (RESTful APIs)
- **Spring Data MongoDB** (Database interaction & derived queries)
- **Spring Security** (Authentication & access control)
- **Jakarta Bean Validation** (Request body payload validation)
- **Maven** (Dependency management & build tool)

### Frontend
- **HTML5 & CSS3** (Vanilla styling with modern dark mode aesthetics)
- **Vanilla JavaScript (ES6)** (Asynchronous `fetch()` API with HTTP Basic Auth headers)
- *No heavy frameworks (React/Angular/Vue) used to keep the codebase easy to understand.*

### Database
- **MongoDB** (Supports both local MongoDB instance and MongoDB Atlas Cloud Cluster)

---

## 🏗️ Architecture Overview

```text
Frontend (HTML5 / CSS3 / Vanilla JS fetch)
            ↓  HTTP Requests with Authorization: Basic header
REST Controller Layer (@RestController)
            ↓  Passes payload to Service Layer
Spring Security Filter Chain (SecurityConfig & CustomUserDetailsService)
            ↓  Authenticates credentials & authorizes endpoints
Service Layer (@Service)
            ↓  Business logic (BCrypt, aggregate balance, ownership validation)
Repository Layer (@Repository / MongoRepository)
            ↓  BSON document queries
MongoDB Database ("users", "incomes", "expenses" collections)
```

---

## 📁 Project Structure

```text
Personal-Finance-Tracer
│
├── pom.xml                                      <-- Maven dependencies
├── README.md                                    <-- Project documentation
└── src
    └── main
        ├── java
        │   └── com
        │       └── example
        │           └── financetracker
        │               ├── FinanceTrackerApplication.java
        │               ├── config
        │               │   ├── PasswordEncoderConfig.java
        │               │   └── SecurityConfig.java
        │               ├── controller
        │               │   ├── AuthController.java
        │               │   ├── IncomeController.java
        │               │   ├── ExpenseController.java
        │               │   └── SummaryController.java
        │               ├── dto
        │               │   ├── RegisterRequest.java
        │               │   ├── RegisterResponse.java
        │               │   ├── IncomeRequest.java
        │               │   ├── IncomeResponse.java
        │               │   ├── ExpenseRequest.java
        │               │   ├── ExpenseResponse.java
        │               │   ├── SummaryResponse.java
        │               │   └── ErrorResponse.java
        │               ├── exception
        │               │   ├── ResourceNotFoundException.java
        │               │   ├── DuplicateResourceException.java
        │               │   └── GlobalExceptionHandler.java
        │               ├── model
        │               │   ├── User.java
        │               │   ├── Income.java
        │               │   └── Expense.java
        │               ├── repository
        │               │   ├── UserRepository.java
        │               │   ├── IncomeRepository.java
        │               │   └── ExpenseRepository.java
        │               └── service
        │                   ├── UserService.java
        │                   ├── IncomeService.java
        │                   ├── ExpenseService.java
        │                   ├── SummaryService.java
        │                   └── CustomUserDetailsService.java
        └── resources
            ├── application.properties           <-- Server & MongoDB configuration
            └── static                           <-- Single Page Application assets
                ├── index.html
                ├── style.css
                └── app.js
```

---

## 📡 REST API Endpoints

### 🔑 Authentication Endpoints (Public)
| Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Register a new user | `{ "username", "email", "password" }` |

### 💵 Income Endpoints (Authenticated)
| Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/income` | Add a new income record | `{ "source", "amount", "date", "description" }` |
| `GET` | `/api/income` | Get all incomes for logged-in user | None |
| `GET` | `/api/income/{id}` | Get specific income by ID | None |
| `PUT` | `/api/income/{id}` | Update specific income record | `{ "source", "amount", "date", "description" }` |
| `DELETE` | `/api/income/{id}` | Delete specific income record | None |

### 🛒 Expense Endpoints (Authenticated)
| Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/expenses` | Add a new expense record | `{ "description", "amount", "category", "date" }` |
| `GET` | `/api/expenses` | Get all expenses for logged-in user | None |
| `GET` | `/api/expenses/{id}` | Get specific expense by ID | None |
| `PUT` | `/api/expenses/{id}` | Update specific expense record | `{ "description", "amount", "category", "date" }` |
| `DELETE` | `/api/expenses/{id}` | Delete specific expense record | None |

### 📊 Summary Endpoint (Authenticated)
| Method | Endpoint | Description | Response Payload |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/summary` | Get financial metrics for logged-in user | `{ "totalIncome", "totalExpenses", "balance" }` |

---

## ⚙️ Prerequisites & Setup

### 1. Requirements
- **JDK 17** or higher installed.
- **Apache Maven 3.8+** installed.
- **MongoDB** running locally on `localhost:27017` **OR** a MongoDB Atlas Cloud cluster URI.

### 2. Database Configuration
Open `src/main/resources/application.properties` and verify your connection string:

#### For Local MongoDB:
```properties
server.port=8080
spring.data.mongodb.uri=mongodb://localhost:27017/finance_tracker_db
```

#### For MongoDB Atlas Cloud:
```properties
server.port=8080
spring.data.mongodb.uri=mongodb+srv://<USERNAME>:<PASSWORD>@<CLUSTER_URL>/finance_tracker_db?retryWrites=true&w=majority
```

### 3. Build & Run
Open terminal in the project root directory and run:

```bash
# Clean and compile the project
mvn clean compile

# Run the Spring Boot Application
mvn spring-boot:run
```

### 4. Access Application
Open your web browser and navigate to:
```text
http://localhost:8080
```

---

## 🔮 Future Enhancements

- **JWT Authentication:** Upgrade from HTTP Basic Auth to stateless JSON Web Tokens (`Bearer` tokens).
- **Interactive Charts:** Integrate Chart.js or D3.js to render expense category pie charts.
- **Budget Thresholds:** Set monthly spending limits per category with warning notifications.
- **Export to CSV/PDF:** Enable users to export monthly financial transaction reports.

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check out the repository issues page.

---

## 📝 License

Distributed under the MIT License. See `LICENSE` for more information.
