# JDBC Practice Project — com.mysql

A Java Maven project where I practiced all core **JDBC (Java Database Connectivity)** concepts using **MySQL** as the database.

---

## Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| MySQL | 8.x |
| MySQL Connector/J | 9.3.0 |
| Maven | 3.x |
| IDE | Eclipse EE |

---

## JDBC Concepts Covered

### 1. Basic Database Connection (`com.databaseconnection`)
- Loading the MySQL JDBC driver using `Class.forName()`
- Connecting to MySQL using `DriverManager.getConnection()`
- Running basic SQL queries

### 2. JDBC with Cartoon Data (`com.jdbc.cartoon`)
- Inserting records (`SetData.java`)
- Fetching/reading records (`GetData.java`)
- Model class for data (`Cartoon.java`)

### 3. PreparedStatement (`com.preparestatement`)
- Inserting data safely using `PreparedStatement`
- Fetching all records (`getAllData.java`)
- Preventing SQL injection with parameterized queries

### 4. Batch Processing (`com.mysql.batchProcessing`)
- Inserting multiple records in one go using `addBatch()` and `executeBatch()`
- Better performance for bulk inserts

### 5. Callable Statement / Stored Procedures (`com.mysql.callablestatement`, `com.mysql.series`)
- Calling MySQL stored procedures from Java using `CallableStatement`
- Fetching data via procedures (`GetDataByProcedures.java`)
- Updating data via procedures (`UpdateData.java`)

### 6. Transactions (`com.mysql.jdbc.transaction`)
- Using `connection.setAutoCommit(false)`
- Manual `commit()` and `rollback()`
- Ensuring data consistency across multiple queries

### 7. CRUD Projects
- **Hotel Management** (`com.mysql.com.mysql`) — Insert, display, and manage hotel records
- **Tourism / RTO** (`com.mysql.com.mysql.tourism`) — Car and tourist place data with DAO pattern
- **Cartoon DB** (`com.jdbc.cartoon`) — Full CRUD on cartoon data

### 8. Multithreading (`com.multithreading`)
- Creating threads by extending `Thread` and implementing `Runnable`
- `sleep()` and `join()` methods
- Thread priority
- Synchronization — `synchronized` keyword at method and class level
- Inner class threads

---

## Project Structure

```
src/main/java/
├── com/databaseconnection/     # Basic JDBC connection
├── com/jdbc/cartoon/           # CRUD with Cartoon data
├── com/preparestatement/       # PreparedStatement examples
├── com/mysql/batchProcessing/  # Batch insert
├── com/mysql/callablestatement/# CallableStatement
├── com/mysql/jdbc/transaction/ # Transaction management
├── com/mysql/series/           # Stored procedures
├── com/mysql/com/mysql/        # Hotel CRUD project
│   └── tourism/                # Tourism/Car DAO project
├── com/multithreading/         # Multithreading practice
│   ├── joinMethod/
│   └── synchronization/
└── com/practice/               # Extra practice
```

---

## How to Run

1. Make sure **MySQL** is running on your machine
2. Create a database and update the connection details in `ConnectionProvider.java`:
   ```java
   String url = "jdbc:mysql://localhost:3306/your_database";
   String username = "your_username";
   String password = "your_password";
   ```
3. Import the project in **Eclipse EE** as a Maven project
4. Run any individual class that has a `main()` method

---

## Author

**Rajesh Sohani**  
GitHub: [@rajeshsohani53](https://github.com/rajeshsohani53)
