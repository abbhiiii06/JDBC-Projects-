JDBC CRUD Operations – Standard JDBC & Enterprise JDBC
📌 Project Overview

This project demonstrates CRUD (Create, Read, Update, Delete) operations using JDBC (Java Database Connectivity) in two different approaches:

Standard JDBC – Implemented using the Employee example with DriverManager, Statement, and exception handling.
Enterprise JDBC – Implemented using the Student example with DriverManager, PreparedStatement, and Try-With-Resources for automatic resource management.

The main objective of this project is to understand how Java applications connect with databases and perform different database operations using JDBC.

🛠️ Technologies Used
Java
JDBC (Java Database Connectivity)
MySQL Database
MySQL JDBC Driver
IntelliJ IDEA
SQL
📂 Project Structure
text
JDBC-CRUD-Project/
│
├── Standard-JDBC/
│   ├── Employee.java
│   ├── EmployeeDAO.java
│   ├── EmployeeMain.java
│   └── DatabaseConnection.java
│
├── Enterprise-JDBC/
│   ├── Student.java
│   ├── StudentDAO.java
│   ├── StudentMain.java
│   └── DatabaseConnection.java
│
└── README.md

1️⃣ Standard JDBC – Employee CRUD Operations

In the Standard JDBC implementation, CRUD operations are performed using the Employee example.

Concepts Used
DriverManager – Establishes a connection between Java and the database.
Connection – Represents the database connection.
Statement – Executes SQL queries.
SQLException – Handles database-related exceptions.
Manual resource closing using close().
CRUD Operations
Operation	Description
Create	Insert a new employee into the database
Read	Retrieve all employee records
Read By ID	Retrieve an employee using employee ID
Update	Update existing employee details
Delete	Delete an employee using employee ID
JDBC Workflow
Load/register the JDBC driver.
Establish a database connection using DriverManager.getConnection().
Create a Statement object.
Write and execute SQL queries.
Handle exceptions using try-catch.
Close database resources manually.
Example JDBC Methods
java
Connection con = DriverManager.getConnection(url, username, password);

Statement stmt = con.createStatement();

// Insert, Update and Delete
stmt.executeUpdate("INSERT INTO employee VALUES (1, 'John', 25000)");

// Retrieve records
ResultSet rs = stmt.executeQuery("SELECT * FROM employee");

// Close resources
rs.close();
stmt.close();
con.close();

2️⃣ Enterprise JDBC – Student CRUD Operations

In the Enterprise JDBC implementation, CRUD operations are performed using the Student example.

This approach follows better coding practices by using PreparedStatement and Try-With-Resources.

Concepts Used
DriverManager – Establishes the database connection.
Connection – Manages the database connection.
PreparedStatement – Executes parameterized SQL queries.
ResultSet – Stores and processes retrieved records.
Try-With-Resources – Automatically closes database resources.
SQLException – Handles database exceptions.
CRUD Operations
Operation	Description
Create	Insert a new student record
Read All	Retrieve all student records
Read By ID	Retrieve a student using student ID
Update	Update student information
Delete	Delete a student record
Example: PreparedStatement
java
String sql = "INSERT INTO student (id, name, marks) VALUES (?, ?, ?)";

try (Connection con = DriverManager.getConnection(url, username, password);
     PreparedStatement ps = con.prepareStatement(sql)) {

    ps.setInt(1, 101);
    ps.setString(2, "Rahul");
    ps.setInt(3, 85);

    int result = ps.executeUpdate();

    System.out.println(result + " record inserted successfully");

} catch (SQLException e) {
    e.printStackTrace();
}

Advantages of Enterprise JDBC
Automatically closes resources.
Prevents resource leaks.
Uses parameterized SQL queries.
Helps prevent SQL injection.
Improves code readability and maintainability.
Suitable for developing larger applications.
3️⃣ Important JDBC Methods and Their Uses

Understanding JDBC methods is important when performing database operations.

A. executeQuery()
Used to execute SELECT statements.
Returns a ResultSet.
Used for retrieving records from the database.
Supports retrieving all records and records by ID.

Example:

java
ResultSet rs = stmt.executeQuery("SELECT * FROM student");

B. executeUpdate()
Used for INSERT operations.
Used for UPDATE operations.
Used for DELETE operations.
Also used for SQL statements that create or modify database structures, such as CREATE TABLE.
Returns an integer representing the affected row count for DML operations.

Examples:

java
// INSERT
stmt.executeUpdate("INSERT INTO student VALUES (101, 'Rahul', 85)");

// UPDATE
stmt.executeUpdate("UPDATE student SET marks = 90 WHERE id = 101");

// DELETE
stmt.executeUpdate("DELETE FROM student WHERE id = 101");

// CREATE TABLE
stmt.executeUpdate("CREATE TABLE student (id INT, name VARCHAR(50), marks INT)");

C. execute()
Can execute different types of SQL statements.
Can execute SELECT, INSERT, UPDATE, DELETE and DDL statements.
Returns a boolean:
true – The first result is a ResultSet.
false – The first result is an update count or there is no result.

Example:

java
boolean result = stmt.execute("SELECT * FROM student");

JDBC Method Comparison
JDBC Method	Purpose	Return Type
executeQuery()	SELECT	ResultSet
executeUpdate()	INSERT, UPDATE, DELETE, DDL	int
execute()	General SQL execution	boolean

Important: executeQuery() is not used for CREATE, INSERT or UPDATE operations. Use executeUpdate() for those operations.

4️⃣ Difference Between Standard JDBC and Enterprise JDBC
Standard JDBC	Enterprise JDBC
Uses Statement	Uses PreparedStatement
Uses Employee example	Uses Student example
Uses manual resource closing	Uses Try-With-Resources
SQL queries are generally created as strings	SQL queries use placeholders (?)
Requires careful manual resource management	Automatically closes resources
More suitable for learning basic JDBC	Follows better practices for application development
5️⃣ SQL Operations Covered

The following SQL operations are implemented in this project:

SQL Operation	SQL Command	JDBC Method
Create Table	CREATE	executeUpdate()
Insert Record	INSERT	executeUpdate()
Retrieve All	SELECT	executeQuery()
Retrieve By ID	SELECT WHERE	executeQuery()
Update Record	UPDATE	executeUpdate()
Delete Record	DELETE	executeUpdate()
6️⃣ Exception Handling

In the Standard JDBC implementation, database exceptions are handled using try-catch-finally blocks.

java
try {
    // JDBC operations

} catch (SQLException e) {
    e.printStackTrace();

} finally {
    // Manually close resources
}


In the Enterprise JDBC implementation, exceptions are handled using try-catch along with Try-With-Resources.

java
try (Connection con = DriverManager.getConnection(url, username, password)) {

    // JDBC operations

} catch (SQLException e) {
    e.printStackTrace();
}

7️⃣ How to Run the Project
Clone or download this repository.
Open the project in Eclipse or IntelliJ IDEA.
Install and configure MySQL.
Add the MySQL JDBC Driver to the project.
Create the required database.
Create the Employee and Student tables.
Update database URL, username and password.
Run the respective main classes.
Test all CRUD operations.
Database Connection Example
java
String url = "jdbc:mysql://localhost:3306/your_database";
String username = "root";
String password = "your_password";

Connection con = DriverManager.getConnection(url, username, password);

🎯 Learning Outcomes

By completing this project, I learned:

How to connect Java applications with MySQL using JDBC.
How to use DriverManager to establish database connections.
How to perform CRUD operations using Statement.
How to perform CRUD operations using PreparedStatement.
How to retrieve all records from a database.
How to retrieve individual records using ID.
How to update and delete database records.
How to handle database exceptions using SQLException.
How to use Try-With-Resources for automatic resource management.
The difference between Standard JDBC and Enterprise JDBC.
The difference between executeQuery(), executeUpdate() and execute().
📌 Conclusion

This project provides practical knowledge of JDBC by implementing CRUD operations through two approaches.

The Standard JDBC Employee example demonstrates basic JDBC concepts using Statement and exception handling.

The Enterprise JDBC Student example demonstrates improved database programming practices using PreparedStatement and Try-With-Resources.

Both implementations helped me understand database connectivity, SQL execution, exception handling and resource management in Java.

Project Status: Completed ✅

Main Topic: Java Database Connectivity (JDBC)

CRUD Operations: Create, Read, Update and Delete