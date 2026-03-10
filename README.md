# Hibernate Product Management System

A complete Hibernate ORM project demonstrating CRUD operations with Product entity using JPA annotations.

## Project Structure

```
fsad-experiment2/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/fsad/
│   │   │       ├── entity/
│   │   │       │   └── Product.java
│   │   │       ├── util/
│   │   │       │   └── HibernateUtil.java
│   │   │       └── ProductApp.java
│   │   └── resources/
│   │       └── hibernate.cfg.xml
├── pom.xml
└── README.md
```

## Features

### 1. Product Entity
- **Fields**: id (primary key), name, description, price, quantity
- **ID Generation Strategy**: IDENTITY (auto-increment)
- **JPA Annotations**: @Entity, @Table, @Column, @GeneratedValue

### 2. ID Generation Strategies Implemented

The project uses `GenerationType.IDENTITY` which:
- Relies on database auto-increment feature
- MySQL generates sequential IDs automatically
- Suitable for single database deployments

**Other strategies available** (can be modified in Product.java):
- `GenerationType.AUTO`: Hibernate selects appropriate strategy
- `GenerationType.SEQUENCE`: Uses database sequence (Oracle, PostgreSQL)
- `GenerationType.TABLE`: Uses separate table for ID generation

### 3. CRUD Operations

#### Insert
```java
insertProduct("Laptop", "High-performance laptop", 75000, 10);
```

#### Retrieve
```java
retrieveProduct(1);  // Get by ID
retrieveAllProducts();  // Get all products
```

#### Update
```java
updateProductPrice(1, 72000);
updateProductQuantity(2, 45);
```

#### Delete
```java
deleteProduct(5);  // Delete discontinued product
```

## Prerequisites

- Java 11 or higher
- MySQL Server
- Maven 3.6+

## Setup Instructions

### 1. Create Database
```sql
CREATE DATABASE fsad_db;
```

### 2. Update Database Credentials
Edit `src/main/resources/hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/fsad_db</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">root</property>
```

### 3. Build Project
```bash
mvn clean install
```

### 4. Run Application
```bash
mvn exec:java -Dexec.mainClass="com.fsad.ProductApp"
```

## Database Schema

The `products` table is automatically created with:
- `id` (INT, PRIMARY KEY, AUTO_INCREMENT)
- `name` (VARCHAR, NOT NULL)
- `description` (VARCHAR)
- `price` (DOUBLE, NOT NULL)
- `quantity` (INT, NOT NULL)

## Configuration Details

### Hibernate Properties (hibernate.cfg.xml)
- **Dialect**: MySQL8Dialect
- **Show SQL**: true (logs all SQL queries)
- **Format SQL**: true (formats SQL for readability)
- **hbm2ddl.auto**: update (creates/updates schema automatically)

## Sample Output

```
=== Inserting Products ===
Product inserted: Product{id=1, name='Laptop', description='High-performance laptop', price=75000.0, quantity=10}

=== Retrieving Product by ID ===
Retrieved: Product{id=1, name='Laptop', description='High-performance laptop', price=75000.0, quantity=10}

=== Updating Product Price ===
Product price updated: Product{id=1, name='Laptop', description='High-performance laptop', price=72000.0, quantity=10}

=== Deleting Product ===
Product deleted with ID: 5
```

## Dependencies

- Hibernate ORM 5.6.14
- MySQL Connector 8.0.33
- JPA API 2.2

## Author

KL University - FSAD Experiment 2
