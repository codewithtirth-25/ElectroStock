# ElectroStock – Shop Management System

A starter full-stack inventory management application for electrical shops.

## Stack
- Java 21, Spring Boot 3.4, Spring Security, JWT, Spring Data JPA
- PostgreSQL
- React + Vite

## Features included
- JWT login and role-based access (`OWNER`, `STAFF`)
- Product CRUD
- Shop and godown stock quantities
- Supplier, billing date, stock-arrived date, warranty and guarantee fields
- Product search/listing
- Owner can create staff accounts (`POST /api/users`)
- Basic stock summary dashboard
- Attendance API foundation (staff can view their own records; owner can view all)

This is a working MVP foundation, not a production-audited commercial system. Before real deployment, add password reset, refresh-token rotation, audit logs, backups, rate limiting, tests, HTTPS, and stronger validation.

## 1. Prerequisites
- JDK 21
- Node.js LTS + npm
- PostgreSQL

## 2. Create database
In PostgreSQL, create a database named `electrostock`:
```sql
CREATE DATABASE electrostock;
```

## 3. Configure backend
Copy `backend/src/main/resources/application-example.properties` to `application.properties`, then set your PostgreSQL username/password and a long random JWT secret (at least 32 characters).

Run:
```bash
cd backend
mvn spring-boot:run
```
Backend runs at `http://localhost:8080`.

On first start, the app creates an owner account only if `APP_OWNER_EMAIL` and `APP_OWNER_PASSWORD` are set in the environment. Set them before starting:
- Windows PowerShell:
```powershell
$env:APP_OWNER_EMAIL="owner@example.com"
$env:APP_OWNER_PASSWORD="ChangeThisPassword123!"
mvn spring-boot:run
```
Change this password immediately after setup. Do not commit real credentials.

## 4. Run frontend
In another terminal:
```bash
cd frontend
npm install
npm run dev
```
Open the URL printed by Vite (usually `http://localhost:5173`).

## 5. GitHub upload
From the project root:
```bash
git init
git add .
git commit -m "Initial ElectroStock project"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/ElectroStock.git
git push -u origin main
```

## Important
- Never commit `application.properties`, `.env`, passwords, JWT secrets, database dumps, `node_modules`, or `target`.
- The frontend expects the backend at `http://localhost:8080`.
- This repository does not include real customer/shop data.
