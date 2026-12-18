# Database Training Modules

This directory contains Java database training modules covering JDBC and JPA/Hibernate.

## Modules

### 1. JDBC Training (`jdbc-training/`)
- **Purpose**: Learn JDBC API for database connectivity
- **Topics**: JDBC basics, SQL connection, Statement, ResultSet, PreparedStatement, batch processing, CallableStatement, DAO pattern, simple transactions, connection pooling, pluggable DB config
- **Technology**: Plain JDBC with MySQL
- **Package**: `com.training.database`

### 2. JPA Hibernate (`jpa-hibernate/`)
- **Purpose**: Learn plain JPA annotations and Hibernate ORM without Spring
- **Topics**: Entity mapping, SessionFactory bootstrap, CRUD operations, transactions
- **Technology**: Hibernate ORM with MySQL
- **Package**: `com.training.database.jpa`

Spring-based JPA examples are kept separately under `SpringBoot/spring-data-jpa`.

## Database Setup

Both modules use MySQL database. Create a database named `training_db`:

```sql
CREATE DATABASE training_db;
```

## Configuration

`jdbc-training` uses fixed values inside each demo class.
`jpa-hibernate` still uses `src/main/resources/application.properties`.
Recommended order inside `jdbc-training`:
1. `JdbcBasics`
2. `JdbcSqlConnection`
3. `StatementDemo`
4. `ResultSetDemo`
5. `PreparedStatementDemo`
6. `BatchProcessingDemo`
7. `CallableStatementDemo`
8. `DaoPatternDemo`
9. `TransactionDemo`
10. `pluggable/PluggableJdbcDemo`
11. `MongoDbConnectionDemo` as a brief NoSQL example
12. `pooling/HikariPoolingDemo`
13. `pooling/C3p0PoolingDemo`
14. `pooling/Dbcp2PoolingDemo`

## Running the Applications

### JDBC Training
```bash
cd jdbc-training
mvn clean compile exec:java -Dexec.mainClass="com.training.database.JdbcBasics"
```

### JPA Hibernate
```bash
cd jpa-hibernate
mvn clean compile exec:java -Dexec.mainClass="com.training.database.jpa.JpaHibernateDemo"
```

## Project Structure
```
Database/
├── jdbc-training/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/training/database/
│   │   │   └── resources/
│   │   └── test/java/com/training/database/
│   └── pom.xml
└── jpa-hibernate/
    ├── src/
    │   ├── main/
    │   │   ├── java/com/training/database/jpa/
    │   │   └── resources/
    │   └── test/java/com/training/database/jpa/
    └── pom.xml
```
