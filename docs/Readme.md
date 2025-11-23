# Student Management System

A comprehensive Java application demonstrating core Object-Oriented Programming principles, JVM architecture understanding, and modern Java features.

---

##  Quick Start for IntelliJ IDEA

### Import Project into IntelliJ

1. **Open IntelliJ IDEA**
2. **File → Open** → Select the `JAVASYSTEM` folder
3. **Mark Directories:**
    - Right-click `src/main/java` → **Mark Directory as → Sources Root** ( Blue folder)
    - Right-click `src/test/java` → **Mark Directory as → Test Sources Root** ( Green folder)
4. **Configure Project:**
    - **File → Project Structure (⌘; on Mac, Ctrl+Alt+Shift+S on Windows)**
    - **Project** tab:
        - **Project SDK:** Java 11+ (recommended: Java 17)
        - **Project language level:** 11 or higher
        - **Project compiler output:** `JAVASYSTEM/out`
5. **Run the Application:**
    - Open `Main.java` in `src/main/java/com/airtripe/studentmanagement/`
    - Right-click → **Run 'Main.main()'** or click the green ▶️ button

---

##  Requirements

- **JDK:** Java 11 or later (recommended: Java 17 LTS)
- **IDE:** IntelliJ IDEA (Community or Ultimate)
- **Build Tool:** None required (uses standard javac)

---

##  Project Structure

```
JAVASYSTEM/
├── src/
│   ├── main/
│   │   └── java/                    ← Sources Root ( Blue)
│   │       └── com/airtripe/studentmanagement/
│   │           ├── Main.java        ← Entry point
│   │           ├── SystemDemo.java
│   │           ├── entity/           ← Person, Student, GraduateStudent, Course, Enrollment
│   │           ├── service/         ← StudentService, CourseService, EnrollmentService
│   │           ├── util/            ← InputValidator, DateUtil, AIHelper, FileManager
│   │           ├── exception/       ← Custom exceptions
│   │           └── interface_/      ← Searchable, Gradeable
│   └── test/
│       └── java/                    ← Test Sources Root ( Green)
│           ├── StudentServiceTest.java
│           └── IntegrationTest.java
├── docs/                            ← Documentation
│   ├── JVM_Architecture_Report.md
│   ├── IntelliJ_Import_Guide.md
│   ├── Setup_Instructions.md
│   └── API_Documentation.md
├── out/                             ← Compiled .class files
└── README.md
```

---

##  Features

### Core Features
- ✅ Student CRUD operations (Create, Read, Update, Delete)
- ✅ Course management
- ✅ Enrollment management
- ✅ Search functionality
- ✅ Menu-driven console interface
- ✅ Data validation & exception handling

### Advanced Features
- ✅ AI Integration (Auto-grading, Recommendations, Sentiment Analysis, Performance Prediction)
- ✅ File I/O for data persistence
- ✅ Custom exception classes
- ✅ Comprehensive error handling

---

##  Main Menu Options

1. **Student Management** - Add, view, search, update, delete students
2. **Course Management** - Manage courses and view availability
3. **Enrollment Management** - Enroll students, update grades, drop enrollments
4. **AI Features** - Auto-grade, recommendations, sentiment analysis, performance prediction
5. **Reports** - View statistics, average GPA, total counts
6. **Data Management** - Save/load data to/from files

---

##  Running the Project

### In IntelliJ IDEA:

**Method 1: Run Main Application**
1. Open `Main.java`
2. Right-click → **Run 'Main.main()'**
3. Or click the green ▶ button next to `main` method

**Method 2: Run Demo**
1. Open `SystemDemo.java`
2. Right-click → **Run 'SystemDemo.main()'**

**Method 3: Run from Terminal (in IntelliJ)**
```bash
# Compile
javac -d out src/main/java/com/airtripe/studentmanagement/**/*.java

# Run
java -cp out com.airtripe.studentmanagement.Main
```

---

## 🎓 Key Concepts Demonstrated

### 1. **OOP Principles**
- **Encapsulation:** Private attributes with public getters/setters
- **Inheritance:** `Person` → `Student` → `GraduateStudent` (multilevel)
- **Polymorphism:** Method overloading & overriding, dynamic dispatch
- **Abstraction:** Interfaces with default methods

### 2. **Package Structure**
- Proper package hierarchy: `com.airtripe.studentmanagement`
- Package-private and public access modifiers
- Import statements and FQCN usage

### 3. **Design Patterns**
- **Singleton:** Service classes
- **Factory:** Implicit in service creation

### 4. **Modern Java Features**
- Streams API for data processing
- Lambda expressions
- LocalDate API
- Default methods in interfaces

### 5. **Exception Handling**
- Custom exceptions (`StudentNotFoundException`, `InvalidDataException`)
- Try-catch-finally blocks
- Input validation

### 6. **File I/O**
- Object serialization
- Data persistence
- File management

---

##  Testing

### Run Tests in IntelliJ:

1. Open test file (e.g., `StudentServiceTest.java`)
2. Right-click → **Run 'StudentServiceTest'**
3. Or use **Run → Run 'All Tests'**

**Note:** Make sure JUnit is added to project dependencies if needed.

---

##  Documentation

- **JVM Architecture Report:** `docs/JVM_Architecture_Report.md`
- **IntelliJ Import Guide:** `docs/IntelliJ_Import_Guide.md`
- **Setup Instructions:** `docs/Setup_Instructions.md`
- **API Documentation:** `docs/API_Documentation.md`

---

##  Common Issues & Solutions

### Issue: "Cannot find symbol" errors
**Solution:**
- Verify `src/main/java` is marked as Sources Root ( blue folder)
- **File → Invalidate Caches / Restart**

### Issue: Packages not recognized
**Solution:**
- Check directory structure matches package names
- `com.airtripe.studentmanagement` = `src/main/java/com/airtripe/studentmanagement/`

### Issue: JDK not found
**Solution:**
- **File → Project Structure → SDKs**
- Click **+** to add JDK
- Browse to JDK installation (usually `/Library/Java/JavaVirtualMachines/` on Mac)

### Issue: Output directory issues
**Solution:**
- **File → Project Structure → Project**
- Set "Project compiler output" to: `JAVASYSTEM/out`

---

##  Quick Reference

| Concept | Location |
|---------|----------|
| **Source Directory** | `src/main/java/` ( Blue) |
| **Test Directory** | `src/test/java/` ( Green) |
| **Output Directory** | `out/` |
| **Main Class** | `com.airtripe.studentmanagement.Main` |
| **Root Package** | `com.airtripe.studentmanagement` |

---

##  Learning Objectives

✅ Setting up Java development environment  
✅ Understanding JVM architecture and components  
✅ Implementing core OOP principles  
✅ Creating proper package structures  
✅ Using constructors, method overloading, and overriding  
✅ Applying design principles and clean code practices  
✅ Integrating basic AI functionality

---

##  Tips for IntelliJ Users

- **Code Navigation:** `⌘+Click` (Mac) or `Ctrl+Click` (Windows) to jump to definition
- **Quick Search:** `⌘+Shift+F` (Mac) or `Ctrl+Shift+F` (Windows) to search in files
- **Refactor:** `Shift+F6` to rename variables/classes
- **Generate Code:** `⌘+N` (Mac) or `Alt+Insert` (Windows) for getters/setters/constructors
- **Reformat Code:** `⌘+Option+L` (Mac) or `Ctrl+Alt+L` (Windows)

---

##  Notes

- This project demonstrates fundamental Java concepts for educational purposes
- All data is stored in memory by default (use File I/O menu to persist)
- The AI features use simulated algorithms (not real AI/ML models)

---

##  Author

Student Management System - Java Assignment  
Airtribe Academy

---

**Ready to code! **


