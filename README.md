# WarrantyWise

**Electronics Warranty and Claim Management Platform**

WarrantyWise is a full-stack web application designed to simplify electronics warranty management and streamline the warranty claim process.

It provides a centralized platform where customers can register their electronic products, store purchase invoices, monitor warranty validity, and raise warranty claims. Service partners can process assigned claims, while administrators manage users and service partners.

> **Project Status:** Under Development

## Problem Statement

Managing product warranties and warranty claims can be inconvenient for both customers and service providers. Purchase invoices may get misplaced, warranty details can be difficult to track, and claim progress often lacks transparency.

WarrantyWise aims to address these challenges through a centralized digital platform.

## Key Objectives

- Digitize electronics warranty records.
- Maintain purchase invoices as warranty evidence.
- Simplify warranty claim submission.
- Provide transparent claim status tracking.
- Enable role-based access for customers, service partners, and administrators.

## User Roles

| Role | Responsibilities |
|---|---|
| CUSTOMER | Register products, upload invoices, view warranties, submit claims, and track claim progress. |
| PARTNER_USER | Review assigned claims, request additional information, and update claim status. |
| ADMIN | Manage users, service partners, product categories, and monitor claims. |

## Core Features

### Customer Module
- User registration and login.
- Electronic product registration.
- Mandatory purchase invoice upload.
- Automatic warranty end-date calculation.
- Warranty status tracking.
- Warranty claim submission.
- Claim document uploads.
- Claim progress tracking.

### Service Partner Module
- View assigned warranty claims.
- Review claim details and supporting documents.
- Request additional information.
- Approve or reject claims with a reason.
- Update service progress.

### Admin Module
- Manage application users.
- Manage service partners.
- Manage product categories.
- Monitor warranty claims.
- View audit records.

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | React.js, Vite |
| Backend | Java, Spring Boot |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Security | Spring Security, JWT |
| Build Tool | Maven |
| Version Control | Git, GitHub |

## System Architecture

WarrantyWise follows a layered backend architecture with a separate React frontend.

```text
              React Frontend
                    |
                REST APIs
                    |
             Spring Boot Backend
                    |
       -----------------------------
       |             |             |
    Controller    Service      Repository
       |             |             |
       -----------------------------
                    |
                MySQL DB
```

## Project Structure

```text
WarrantyWise/
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   └── ...
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── ...
│
├── database/
│
├── .gitignore
└── README.md
```

## Business Rules

- Only electronics products are supported in the initial version.
- Purchase invoice upload is mandatory during product registration.
- Customers enter purchase date and warranty duration manually.
- The backend calculates the warranty end date.
- A customer can submit a claim only for their own registered product.
- Warranty must be active when the claim is submitted.
- Customers cannot access claims belonging to other customers.
- Service partners can process only claims assigned to their organization.
- Claim status changes are recorded in claim history.

## Claim Lifecycle

```text
SUBMITTED
    |
UNDER_REVIEW
    |
    +------> INFO_REQUIRED
    |              |
    |         CUSTOMER RESPONSE
    |              |
    <--------------
    |
    +------> APPROVED
    |           |
    |       IN_SERVICE
    |           |
    |        RESOLVED
    |           |
    |         CLOSED
    |
    +------> REJECTED
```

## Getting Started

### Prerequisites

Install the following:

- Java 25
- Node.js and npm
- MySQL Server
- IntelliJ IDEA (recommended)
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/DivyaBorade/WarrantyWise.git
cd WarrantyWise
```

### 2. Configure the Database

Create the MySQL database:

```sql
CREATE DATABASE warrantywise_db;
```

Configure the database connection in:

`backend/src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/warrantywise_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

Use your own local database credentials. Never commit actual passwords or secrets.

### 3. Run the Backend

Open a terminal inside the `backend` directory.

For Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

### 4. Run the Frontend

Open another terminal inside the `frontend` directory.

```bash
npm install
npm run dev
```

Open the local URL displayed by Vite, usually:

`http://localhost:5173`

## Security

The application is being developed with the following security principles:

- Password hashing using BCrypt.
- JWT-based authentication.
- Role-based authorization.
- Server-side access control.
- Customer data ownership validation.
- Service partner assignment validation.

## Future Enhancements

- Automatic invoice data extraction using OCR.
- Email and in-app notifications.
- Dashboard analytics.
- Cloud-based document storage.
- Advanced claim reporting.

## Author

**Divya Borade**

GitHub: [@DivyaBorade](https://github.com/DivyaBorade)

---

*WarrantyWise — Making electronics warranty management simpler and more transparent.*