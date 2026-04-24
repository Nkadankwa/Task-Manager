# Taskm — Full Stack Task Management App

## Overview

Taskm is a full-stack web application built with:

* **Backend:** Spring Boot + MyBatis + Spring Security
* **Frontend:** Vue 3 (Vite)
* **Database:** PostgreSQL (production) / MySQL (local optional)

The frontend is compiled and served directly by Spring Boot, resulting in a **single deployable JAR**.

---

## Architecture

```
Vue (built) → Spring Boot (static resources)
                       ↓
                 REST API (/api)
                       ↓
                  Database
```

* Frontend and backend share the same origin (`:8080`)
* No CORS issues
* Single deployment artifact

---

## Features

* User authentication (Spring Security)
* Task CRUD operations
* REST API integration
* Production-ready frontend build integration

---

## Project Structure

```
Taskm/
├── src/main/java/...        # Backend (controllers, services, config)
├── src/main/resources/
│   ├── static/              # Built Vue files (index.html + assets)
│   ├── mapper/              # MyBatis XML
│   └── application.properties
├── frontend/ (Vue project)
└── pom.xml
```

---

## Local Development

### 1. Backend

```bash
mvn spring-boot:run
```

Runs on:

```
http://localhost:8080
```

---

### 2. Frontend (dev mode)

```bash
npm install
npm run dev
```

Runs separately:

```
http://localhost:5173
```

---

## Production Build (Merged)

### Step 1 — Build Vue

```bash
npm run build
```

### Step 2 — Copy build output

Copy contents of:

```
dist/
```

into:

```
src/main/resources/static/
```

Expected:

```
static/
  index.html
  assets/
```

---

### Step 3 — Package Spring Boot

```bash
mvn clean package -DskipTests
```

---

### Step 4 — Run

```bash
java -jar target/Taskm-0.0.1-SNAPSHOT.jar
```

Access:

```
http://localhost:8080
```

---

## Environment Variables

The application uses environment variables for database configuration:

```
DATASOURCE_URL
DATASOURCE_USER
DATASOURCE_PASSWORD
```

---

## Example Configuration

### application.properties

```
spring.datasource.driver-class-name=org.postgresql.Driver
spring.datasource.url=${DATASOURCE_URL}
spring.datasource.username=${DATASOURCE_USER}
spring.datasource.password=${DATASOURCE_PASSWORD}

spring.web.resources.static-locations=classpath:/static/
spring.mvc.static-path-pattern=/**
```

---

## Database Setup

### PostgreSQL (Recommended for deployment)

Example:

```
DATASOURCE_URL=jdbc:postgresql://host:5432/taskm
DATASOURCE_USER=your_user
DATASOURCE_PASSWORD=your_password
```

---

