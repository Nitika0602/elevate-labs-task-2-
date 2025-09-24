# Student Record Management System (CLI)

Simple Java CLI CRUD app for managing student records.

## Requirements
- JDK 21+ (tested with `javac 25`)

## Build
```bash
javac -d out src\model\Student.java src\app\StudentManagementSystem.java
```

## Run
```bash
java -cp out app.StudentManagementSystem
```

## Features
- Add, view, update, delete students
- Uses `ArrayList<Student>`
- Demonstrates encapsulation with getters/setters

## Sample Run
```
===============================
Student Record Management v1.0.0
Author: Mann Maheshwari
===============================

=== Student Record Management ===
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Exit
Choose an option: 2

-- Students --
Student{id=101, name='Aarav', marks=88.5}
Student{id=102, name='Isha', marks=92.0}
```

## Notes
- Kept code simple and readable for internship task.
- Uses `ArrayList` and basic OOP (encapsulation, toString, equals/hashCode).
