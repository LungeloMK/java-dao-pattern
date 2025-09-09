# Java DAO Pattern Implementation

A comprehensive Java application demonstrating the Data Access Object (DAO) pattern with a Student Management System using Apache Derby database.

## 📋 Project Overview

This project consists of two main components:
- **DAOLibrary**: Core DAO pattern implementation with generic interface and database operations
- **DAOApp**: Console application demonstrating CRUD operations for student management

## 🏗️ Architecture

The project follows the DAO (Data Access Object) design pattern, which provides an abstraction layer between the business logic and data persistence layer.

### Project Structure
```
DAOLibrary/
├── src/
│   ├── za/ac/tut/
│   │   ├── entity/
│   │   │   └── Student.java          # Student entity class
│   │   └── bl/
│   │       ├── DAO.java              # Generic DAO interface
│   │       └── StudentDB.java        # Student-specific DAO implementation
│   └── daoapp/
│       └── DAOApp.java              # Main application class
├── build/
├── dist/
│   └── DAOLibrary.jar               # Compiled JAR file
├── nbproject/                       # NetBeans project files
└── README.md
```

## 🚀 Features

- **Generic DAO Interface**: Reusable interface for any entity type
- **Student Management**: Complete CRUD operations for student records
- **Database Integration**: Apache Derby database connectivity
- **Console Interface**: User-friendly menu-driven application
- **Error Handling**: Comprehensive exception handling
- **Input Validation**: Robust input validation for user data

## 🛠️ Technologies Used

- **Java 8+**
- **Apache Derby Database**
- **JDBC** for database connectivity
- **NetBeans IDE**

## 📦 Prerequisites

- Java Development Kit (JDK) 8 or higher
- Apache Derby Database Server
- NetBeans IDE (optional)

## 🗄️ Database Setup

The application connects to an Apache Derby database with the following configuration:
- **Database URL**: `jdbc:derby://localhost:1527/StudentsDB`
- **Username**: `app`
- **Password**: `123`

### Required Database Table
```sql
CREATE TABLE StudentsTBL (
    StudentNumber INTEGER PRIMARY KEY,
    Name VARCHAR(50),
    Surname VARCHAR(50)
);
```

## 🎯 Usage

### Running the Application

1. Ensure Apache Derby is running on `localhost:1527`
2. Compile and run the `DAOApp` class
3. Follow the menu prompts to perform operations

### Available Operations

1. **Add Student** - Insert a new student record
2. **Delete Student** - Remove a student by student number
3. **Update Student** - Modify existing student information
4. **Get Student** - Retrieve a specific student by number
5. **Get All Students** - Display all student records
6. **Exit** - Close the application

## 💻 Code Examples

### Creating a Student
```java
Student student = new Student(12345, "John", "Doe");
studentDB.add(student);
```

### Retrieving a Student
```java
Student student = studentDB.get(12345);
if (student != null) {
    System.out.println(student.getName() + " " + student.getSurname());
}
```

### Updating a Student
```java
Student student = new Student(12345, "Jane", "Smith");
studentDB.update(student);
```

## 🏛️ DAO Pattern Benefits

- **Separation of Concerns**: Business logic separated from data access
- **Reusability**: Generic interface can be implemented for any entity
- **Testability**: Easy to mock DAO implementations for unit testing
- **Maintainability**: Changes to data access don't affect business logic
- **Flexibility**: Can switch between different data sources easily

## 📝 Key Classes

### DAO Interface
```java
public interface DAO<T> {
    T get(Integer code);
    List<T> getAll();
    boolean add(T t);
    boolean update(T t);
    boolean delete(T t);
}
```

### Student Entity
```java
public class Student {
    private Integer studNum;
    private String name;
    private String surname;
    // Constructors, getters, setters, toString()
}
```

### StudentDB Implementation
Implements the DAO interface with JDBC operations for student management.

## 🔧 Configuration

Update database connection parameters in `StudentDB.java`:
```java
Connection theConnection = DriverManager.getConnection(
    "jdbc:derby://localhost:1527/StudentsDB", 
    "app", 
    "123"
);
```

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

Created as a demonstration of the DAO design pattern in Java.

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check the issues page.

## 📞 Support

If you have any questions or need help with this project, please open an issue or contact the author.

---

**Note**: This project is designed for educational purposes to demonstrate the DAO pattern implementation in Java.
