# 📘 Employee Management System

A simple and interactive Employee Management System built in Java, designed for beginners to understand file handling, OOP concepts, and CRUD operations in console-based applications.

This project allows users to **Add**, **Display**, **Search**, **Modify**, and **Delete** employee records stored in a plain-text file (`Employee_Record.txt`).

---

## 🚀 Features

- ➕ **Add new employee** – Create and save employee records
- 📄 **Display all employees** – View complete employee list
- 🔍 **Search employee by ID** – Find specific employees quickly
- ✏️ **Modify employee details** – Update existing records
- 🗑️ **Delete employee record** – Remove employees from the system
- 💾 **Persistent storage** using file I/O
- 🧱 **Follows Object-Oriented Design** principles
- 🖥️ **Console-based menu system** for easy interaction

---

## 🛠️ Tech Stack

- **Java** (JDK 8+ or JDK 17 recommended)
- **VS Code** or any Java IDE
- **File I/O** for persistent storage

---

## 📂 Project Structure

```
EmployeeManagement/
 ├── src/
 │    ├── Employee.java
 │    ├── EmployeeManagement.java
 │    └── Main.java
 ├── Employee_Record.txt
 └── README.md
```

---

## ▶️ How to Run the Project

### 1. Install JDK

Download **JDK 17** (recommended): [https://adoptium.net](https://adoptium.net)

Verify installation:

```bash
java -version
```

### 2. Compile the program

Navigate to project folder:

```bash
cd EmployeeManagement
```

Compile all `.java` files:

```bash
javac src/*.java
```

### 3. Run the program

```bash
java -cp src Main
```

---

## 📝 Usage Instructions

After running the program, you will see a menu:

```
==============================
 EMPLOYEE MANAGEMENT SYSTEM
==============================
1. Add New Employee
2. Display All Employees
3. Modify Employee
4. Search Employee
5. Delete Employee
6. Exit
```

Choose an option **(1–6)** to perform a desired action.

All records are stored in:

```
Employee_Record.txt
```

**Example record:**

```
Aman EMP101 Developer 21 500000 1yr
```

---

## 📘 Concepts Used

- **Object-Oriented Programming** (Classes, Objects, Encapsulation)
- **File Handling** (`FileWriter`, `FileReader`, `Scanner`)
- **ArrayList** for record management
- **Basic error handling**
- **Console input/output**

---

## 🧩 Future Enhancements

You can expand this project by adding:

- ✅ Sorting employees by salary, age, or name
- ✅ Filtering by designation/experience
- ✅ GUI using JavaFX or Swing
- ✅ Database integration using MySQL
- ✅ REST API version using Spring Boot

---

## 🤝 Contributions

Feel free to **fork the repo** and open **pull requests**! Suggestions and improvements are welcome.

---

## 📄 License

This project is open-source and available under the **MIT License**.

**Happy Coding! 💻**
