# Global Protect User Application Form

## 1. Project Overview
This project is developed to manage Global Protect VPN user application information.

## 2. Technology Stack
- Backend: Java 8, Spring Boot 2.7.x
- Frontend: Angular
- Database: PostgreSQL
- IDE: IntelliJ IDEA

## 3. Database Configuration

- Database Name: `gp_user_form`
- Database Type: PostgreSQL
- Database Port: `5432`

Database connection settings are configured in:

`backend/demo/src/main/resources/application.properties`

## 4. How to Run Backend

1. Open the Backend project in IntelliJ IDEA.
2. Open `DemoApplication.java`.
3. Check the database connection settings in `application.properties`.
4. Click the Run button.
5. Backend server will start at:

   `http://localhost:8080`

## 5. How to Run Frontend

1. Open the Frontend project folder in VS Code or Terminal.
2. Open the terminal.
3. Install dependencies:

   `npm install`

4. Start Angular application:

   `ng serve`

5. Open the application in your browser:

   `http://localhost:4200`

## 6. API Endpoints

### Authentication API

| Method | API Path | Description |
|---|---|---|
| POST | `/api/auth/login` | User Login |

### Lookup APIs

| Method | API Path | Description |
|---|---|---|
| GET | `/api/positions` | Get Positions |
| GET | `/api/departments` | Get Departments |
| GET | `/api/applications` | Get Applications |
| GET | `/api/environments` | Get Environments |
| GET | `/api/duration-types` | Get Duration Types |
| GET | `/api/user-types` | Get User Types |
| GET | `/api/active-statuses` | Get Active Statuses |

## 7. API Testing

API testing can be performed using Postman.

Example:

- Method: GET
- URL: `http://localhost:8080/api/positions`
- Expected Response: `200 OK`

## 8. Project Developer

- Mya Thandar Ko# gp_user_application_backend