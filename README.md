# 📘 School Management System (LLD - Java)

A modular School Management System built in Java, following Low-Level Design (LLD) principles.
It provides a structured and extensible way to handle students, courses, attendance, exams, finance, and library management.

## 🚀 Features

👨‍🎓 Student Management – Enroll students, assign sections, track details

📚 Course Management – Add courses, assign instructors, manage curriculum

📝 Attendance System – Mark and track attendance for students

🎯 Exam Module – Store results, generate performance reports

💰 Finance Module – Generate invoices, process payments

📖 Library System – Borrow/return books with availability tracking

🏗 LLD Approach – Designed with modular packages for scalability

## System Architecture
![System Architecture](/assets/Diagram.png)

## 🏗 Project Structure
```
src/
 └── school/
     ├── student/        # Student related classes
     ├── course/         # Course and instructor management
     ├── attendance/     # Attendance tracking
     ├── exam/           # Exams & results
     ├── finance/        # Invoices & payments
     ├── library/        # Library books management
     └── SchoolManagementSystemMain.java  # Entry point
```

## ⚙️ Tech Stack

Language: Java (JDK 17+)

Paradigm: Object-Oriented Programming (OOP)

Design: Low-Level Design (LLD), Modular Packages

## ▶️ How to Run
# Navigate to src folder
```
cd src

# Compile all classes

javac school/*/*.java school/SchoolManagementSystemMain.java


# Run the main program

java school.SchoolManagementSystemMain
```

## 📊 Sample Output

```
Student Alice enrolled in section A
Course Calculus assigned to Dr. Smith
Attendance marked: PRESENT
Exam result Alice: 90
Invoice status: PAID
Book borrowed: Effective Java (Available: false)
```

## 📂 .gitignore

```

# Ignore build files
*.class
*.jar

# Ignore IDE specific files
.idea/
*.iml
*.log

# Mac system files
.DS_Store

```

## 📌 Future Enhancements

- REST API for integration with frontend

- Database support (MySQL / PostgreSQL)

- GUI-based or web-based dashboard