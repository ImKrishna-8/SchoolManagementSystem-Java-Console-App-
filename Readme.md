
# 📚 School Management System (Java Console App)

A **Java-based console application** that simulates a simple school management system. It allows a **Principal**, **Teachers**, and **Students** to interact with the system in different roles — each with specific functionalities like adding/viewing teachers/students, profile access, and more.

---

## 🧰 Features

### 👨‍🏫 Principal
- Add a **teacher** (max 5)
- Add a **student** (max 30)
- View all **teachers**
- View all **students**

### 🧑‍💼 Teacher
- Login using teacher ID
- Add new students
- View all students
- View teacher's own profile

### 🎓 Student
- Login using **Enrollment Number**
- View all teachers
- View student's own profile

---

## 🧪 Technologies Used

- Language: **Java (JDK 8+)**
- Input: **Scanner Class**
- Structure: **OOP (Object-Oriented Programming)**

---

## 📂 Folder Structure

```
School.java             # Main file containing all logic
```

> 💡 All logic is written in a single Java file for simplicity. It uses classes `Student`, `Teacher`, and `School` with an `interface` `globalInfo`.

---

## 🧑‍💻 How to Run

### 💻 Prerequisites:
- JDK 8 or higher installed
- Any Java IDE (VS Code, IntelliJ, Eclipse) or terminal

### 🔧 Steps:
1. Save the code into a file named: `School.java`
2. Open terminal or command prompt in the folder containing the file.
3. Compile the program:
   ```bash
   javac School.java
   ```
4. Run the program:
   ```bash
   java School
   ```

---

## 🔐 Login Credentials

| Role       | ID    | Password |
|------------|-------|----------|
| Principal  | 6014  | 2507     |
| Teacher    | Assigned by principal |
| Student    | Assigned by teacher/principal |

---

## 📌 Sample Screens

```
==============================
            SCHOOL
==============================
| 1. Principal              |
| 2. Teacher                |
| 3. Student                |
| 4. Exit                   |
==============================
```

> 💬 Interactive text-based menus for each user role.

---

## 🛠️ Customization

You can:
- Increase `StudentSize` and `TeacherSize` in `globalInfo` interface.
- Add new features like editing or deleting records.
- Save data to files for persistence (currently not supported).

---

## 📄 License

This project is open-source and free to use for educational purposes.
