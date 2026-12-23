⚡ ElectroStock – Shop Management System

ElectroStock is a full-stack inventory and shop management application developed specifically for electrical shops. It provides a centralized platform to manage products, inventory, suppliers, staff, and daily shop operations.

The system is designed to simplify inventory management, improve stock tracking across multiple storage locations, and provide secure access to different users through JWT-based authentication and role-based authorization.

---

🚀 Features

📦 1. Product Management

- Add, update, delete, and view electrical products.
- Maintain product details, pricing, and specifications.
- Organize and manage product records efficiently.

📊 2. Inventory & Stock Management

- Track available product quantities.
- Manage stock across multiple locations, including shops and godowns.
- Monitor inventory levels and stock availability.
- Maintain organized inventory records.

🏭 3. Supplier Management

- Add, update, and manage supplier information.
- Maintain supplier contact details.
- Organize supplier-related records.

🔐 4. Authentication & Authorization

- Secure authentication using JSON Web Tokens (JWT).
- Role-Based Access Control (RBAC).
- Separate access permissions for shop owners and staff.
- Protected frontend routes and backend REST APIs.

👥 5. Staff & Attendance Management

- Manage staff records.
- Track employee attendance.
- Maintain attendance history.
- Organize staff-related information.

📈 6. Reports & Analytics

- Generate inventory reports.
- Monitor stock availability.
- Access organized business and operational information.
- Support better inventory management decisions.

---

🛠️ Technology Stack

Technology| Purpose
Java| Backend programming
Spring Boot| Backend framework
React.js| Frontend development
PostgreSQL| Relational database
Spring Security| Security and authorization
JWT| Token-based authentication
REST APIs| Frontend-backend communication
Maven| Backend dependency management
npm| Frontend package management

---

🏗️ System Architecture

ElectroStock follows a client-server architecture with a React.js frontend communicating with a Spring Boot backend through RESTful APIs.

              CLIENT LAYER
             React.js Frontend
                    |
                    |
              REST APIs
                    |
                    |
             BACKEND LAYER
              Spring Boot
                    |
           Spring Security + JWT
                    |
             Business Logic
                    |
                    |
             DATABASE LAYER
                PostgreSQL

---

👥 User Roles

👤 Shop Owner

- Manage products and inventory.
- Manage suppliers and stock records.
- Monitor stock across shops and godowns.
- Manage staff and access permissions.
- Access reports and business information.
- Monitor staff attendance.

👤 Staff

- Access authorized application features.
- View and manage permitted product records.
- Perform authorized inventory operations.
- Access assigned attendance functionality.

---

🗄️ Database Management

Database: PostgreSQL

The database manages the following information:

- User accounts and roles.
- Product information.
- Inventory and stock records.
- Shop and godown locations.
- Supplier details.
- Staff information.
- Attendance records.
- Reporting-related data.

---

📁 Project Structure

ElectroStock/
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── ...
│   │       └── resources/
│   └── pom.xml
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── assets/
│   └── package.json
│
├── database/
│   └── schema.sql
│
├── screenshots/
│
└── README.md

Note: Update the directory structure to reflect the actual repository.

---

⚙️ Installation & Setup

Prerequisites

Install the following before running the application:

- Java JDK
- Maven
- Node.js and npm
- PostgreSQL
- Git

1. Clone the Repository

git clone https://github.com/your-username/ElectroStock.git

2. Navigate to the Project Directory

cd ElectroStock

3. Backend Setup

Navigate to the backend directory:

cd backend

Build the project:

mvn clean install

Run the Spring Boot application:

mvn spring-boot:run

4. Frontend Setup

Open another terminal and navigate to the frontend directory:

cd frontend

Install dependencies:

npm install

Start the React application:

npm run dev

5. Database Configuration

Create a PostgreSQL database named "electrostock".

Configure the database connection in "application.properties":

spring.datasource.url=jdbc:postgresql://localhost:5432/electrostock
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update

Important: Configure credentials and JWT secrets using environment variables. Never expose sensitive credentials in a public repository.

---

🔒 Security Implementation

ElectroStock uses:

- JWT-based user authentication.
- Role-based access control.
- Spring Security integration.
- Protected REST API endpoints.
- Authorized access to owner and staff functionalities.

---

📸 Application Screenshots

Screenshots of the application interface can be added here to demonstrate the implemented features.

---

💡 Key Highlights

- Full-stack application using Java and React.js.
- Secure authentication and role-based authorization.
- Centralized electrical shop inventory management.
- Multi-location stock tracking across shops and godowns.
- Supplier and staff management.
- Attendance tracking and reporting capabilities.
- PostgreSQL-based relational data management.

---

👨‍💻 Developer

Project Name: ElectroStock – Shop Management System

Developed by : Tirth Patel

Technology Stack: Java | Spring Boot | React.js | PostgreSQL | JWT

---

📄 License

This project is available for educational and demonstration purposes. Add an appropriate open-source license if you intend to distribute it under specific reuse permissions.
