# Academic ERP – Project 4.3: Employee View Salary History

A learning-oriented full-stack MVP using React, Spring Boot, MySQL, JWT and PDFBox.

## Features
- Employee login (JWT)
- Employee dashboard and current salary summary
- Salary payment history
- Download a salary slip PDF for a payment
- Backend derives the employee identity from the JWT; clients cannot choose another employee ID

## Requirements
- Java 17+
- Maven 3.9+
- Node.js 20+
- MySQL 8+

## 1. Database
Create a database:
```sql
CREATE DATABASE academic_erp;
```
Update `backend/src/main/resources/application.properties` if your MySQL username/password differs.

## 2. Start backend
```bash
cd backend
mvn spring-boot:run
```
Backend: http://localhost:8080

On first startup, demo data is inserted:
- Email: `employee@erp.com`
- Password: `Password@123`

The password is stored as a BCrypt hash. Change the demo password before using this beyond local development.

## 3. Start frontend (new terminal)
```bash
cd frontend
npm install
npm run dev
```
Open the Vite URL printed in the terminal (normally http://localhost:5173).

## 4. Try it
1. Sign in with the demo credentials.
2. View current salary and payment history.
3. Click **Download slip** beside a payment.

## API endpoints
- `POST /api/auth/login` – accepts `{ "email": "...", "password": "..." }`
- `GET /api/employees/me` – authenticated employee details
- `GET /api/salary/my-salary` – current salary summary
- `GET /api/salary/history` – authenticated employee's payment history
- `GET /api/salary/{paymentId}/slip` – authenticated employee's PDF slip

## Notes / next improvements
This is a starter academic project, not production payroll software. For a real deployment:
- Use HTTPS and a strong externally managed JWT secret.
- Add refresh-token rotation, account lockout, password reset and audit logging.
- Add pagination and server-side filtering.
- Define payroll approval and correction workflows.
- Avoid using real employee/payroll data in demos.
- Configure CORS for only your deployed frontend domain.
