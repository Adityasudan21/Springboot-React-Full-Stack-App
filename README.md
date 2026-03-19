# Springboot-React-Full-Stack-App
# 🛒 E-Commerce Store

A full-stack e-commerce web application built with **React** on the frontend and **Spring Boot** on the backend, backed by a **PostgreSQL** database.

---

## 🚀 Tech Stack

| Layer | Technology |
|---|---|
| Frontend | React, Axios |
| Backend | Java, Spring Boot, Spring Data JPA, Hibernate |
| Database | PostgreSQL |
| Build Tool | Maven |

---

## ✨ Features

- 📦 **Product Listing** — Browse all available products
- 🔍 **Product Search** — Search by name, brand, category, or description
- ➕ **Add Product** — Add new products with image upload
- ✏️ **Edit Product** — Update existing product details
- 🗑️ **Delete Product** — Remove products
- 🖼️ **Image Upload** — Upload and display product images

---

## 📁 Project Structure

```
ecommerce-app/
├── backend/                  # Spring Boot application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/
│   │   │   │       ├── controller/
│   │   │   │       ├── model/
│   │   │   │       ├── repository/
│   │   │   │       └── service/
│   │   │   └── resources/
│   │   │       └── application.properties
│   └── pom.xml
│
├── frontend/                 # React application
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   └── App.jsx
│   ├── package.json
│   └── .env
│
├── .gitignore
└── README.md
```

---

## ⚙️ Getting Started

### Prerequisites

Make sure you have the following installed:

- [Java 17+](https://www.oracle.com/java/technologies/downloads/)
- [Node.js 18+](https://nodejs.org/)
- [PostgreSQL](https://www.postgresql.org/download/)
- [Maven](https://maven.apache.org/)

---

### 🗄️ Database Setup

1. Open PostgreSQL and create a database:

```sql
CREATE DATABASE ecommerce;
```

2. Update `backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce
spring.datasource.username=your_pg_username
spring.datasource.password=your_pg_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 🔧 Backend Setup (Spring Boot)

```bash
# Navigate to backend folder
cd backend

# Run the application
./mvnw spring-boot:run
```

Backend will start at: `http://localhost:8080`

---

### 🎨 Frontend Setup (React)

```bash
# Navigate to frontend folder
cd frontend

# Install dependencies
npm install

# Start the development server
npm run dev
```

Frontend will start at: `http://localhost:5173`

---

## 🌐 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| GET | `/api/products/search?keyword=` | Search products |
| POST | `/api/products` | Add a new product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |
| GET | `/api/products/{id}/image` | Get product image |

---

## 📸 Screenshots

> _Add your screenshots here_

---

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add some feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License.