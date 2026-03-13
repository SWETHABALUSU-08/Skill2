# Hibernate CRUD Operations Project

## Project Structure
```
HibernateCRUD/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── product/
│       │           ├── entity/
│       │           │   └── Product.java
│       │           ├── dao/
│       │           │   └── ProductDAO.java
│       │           ├── util/
│       │           │   └── HibernateUtil.java
│       │           └── Main.java
│       └── resources/
│           └── hibernate.cfg.xml
└── pom.xml
```

## Setup Instructions

### 1. Database Setup
Create a MySQL database:
```sql
CREATE DATABASE productdb;
```

### 2. Configure Database Connection
Update `hibernate.cfg.xml` with your database credentials:
- username (default: root)
- password (default: root)

### 3. Run the Application
Execute the Main.java class to perform CRUD operations.

## CRUD Operations Implemented

1. **CREATE** - Insert multiple products
2. **READ** - Retrieve product by ID
3. **UPDATE** - Update price and quantity
4. **DELETE** - Delete discontinued product

## ID Generation Strategies

The project uses **IDENTITY** strategy by default. You can test different strategies:

### 1. IDENTITY (Current Implementation)
```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
```
- Database auto-generates ID
- Works with AUTO_INCREMENT in MySQL

### 2. AUTO (Alternative)
```java
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private Long id;
```
- Hibernate chooses the best strategy based on database

### 3. SEQUENCE (Alternative)
```java
@Id
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
@SequenceGenerator(name = "product_seq", sequenceName = "product_sequence", allocationSize = 1)
private Long id;
```
- Uses database sequence
- Better for Oracle, PostgreSQL

## How to Test Different ID Strategies

1. Open `Product.java`
2. Change the `@GeneratedValue` annotation
3. Run the application to see different ID generation behavior

## Dependencies
- Hibernate Core 5.6.15
- MySQL Connector 8.0.33
- Java 8+
