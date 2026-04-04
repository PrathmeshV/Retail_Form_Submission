# 🚀 Full Stack Retail Management System

This project is a **full-stack application** built using:

- ⚙️ **Spring Boot (Backend)**
- ⚛️ **React (Frontend)**
- 🗄️ **PostgreSQL (Database)**

---

## 📌 Project Overview

The application manages:

- User Authentication (Login/Register)
- Company Management
- Order Processing

---

## 🔄 Application Flow

```
Frontend (React + Axios)
        ↓
Controller (Spring Boot)
        ↓
Service Layer (Business Logic)
        ↓
Repository Layer (JPA)
        ↓
Database (PostgreSQL)
```

---

## 🌐 API Structure

### 🔐 Auth APIs

Base Path:
```
/api/auth
```

Endpoints:

- POST /api/auth/register
- POST /api/auth/login
- POST /api/auth/logout
- GET /api/auth/test

---

### 🏢 Company APIs

Base Path:
```
/api/companies
```

Endpoints:

- POST /api/companies
- GET /api/companies
- GET /api/companies/{id}

---

### 📦 Order APIs

Base Path:
```
/api/orders
```

Endpoints:

- POST /api/orders
- GET /api/orders

---

## 🔐 Authentication Flow

### Login Flow

1. Frontend calls /auth/login  
2. Request hits AuthController  
3. Controller calls AuthService  
4. Service validates user and creates session  
5. Returns X-Session-Id  
6. Frontend stores session  

---

## 🏢 Company Flow

1. Frontend sends company data  
2. Controller receives DTO  
3. Service converts DTO → Entity  
4. Repository saves data  

---

## 📦 Order Flow

1. Frontend sends order JSON  
2. Controller receives data  
3. Service processes order (GST, totals, invoice)  
4. Repository saves order  

---

## 🗄️ Entity Mapping (JPA)

Entities:

- User  
- Session  
- Company  
- PurchaseOrder  
- OrderItem  

---

## 🧠 Simple Mental Model

- Controller = Entry point  
- Service = Logic  
- Repository = DB access  
- Entity = DB structure  
- DTO = Data transfer  

---

## 🔁 Standard Flow

```
Frontend → Controller → Service → Repository → Database → Response
```

---

## ⚙️ Configuration

application.properties includes:

- PostgreSQL setup  
- JPA configuration  
- Server port  

---

## 📌 Future Improvements

- Swagger API docs  
- Role-based authentication  
- Redis caching  
- Docker & Kubernetes deployment  
