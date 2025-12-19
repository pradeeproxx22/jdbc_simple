# JDBC Simple Project (Java + PostgreSQL)

This is a **basic JDBC project** created using **Java** and **PostgreSQL**.  
The project demonstrates how to connect a Java application with a PostgreSQL database and perform basic SQL operations.

---

## 🚀 Features
- Connect Java application with PostgreSQL database
- Load JDBC Driver
- Create database connection
- Execute SQL queries using JDBC
- Read data using `ResultSet`
- Proper resource handling

---

## 🛠 Technologies Used
- **Java**
- **PostgreSQL**
- **JDBC (Java Database Connectivity)**
- **VS Code**
- **Git & GitHub**

---

## 📂 Project Structure
jdbc-simple/
├── Main.java
├── .gitignore
└── README.md


---

## 🔑 Prerequisites
Before running this project, make sure you have:
- Java JDK installed
- PostgreSQL installed and running
- pgAdmin 4 (optional, for database management)
- JDBC PostgreSQL Driver

---

## 🗄 Database Details (Example)
- **Database Name:** dbdemo
- **Table Name:** students

```sql
CREATE TABLE students (
    id INT,
    name VARCHAR(50),
    marks INT
);

▶️ How to Run the Project
1️⃣ Compile the Java file
javac -cp postgresql-42.7.8.jar Main.java

2️⃣ Run the program
java -cp .;postgresql-42.7.8.jar Main

🧪 Sample Output
Database Connected Successfully
1 Pradeep 90
2 JP 85

👤 Author

Pradeep Jogi
GitHub: https://github.com/pradeeproxx22


