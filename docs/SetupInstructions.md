# Setup Instructions

## Java Development Environment Setup

This document provides step-by-step instructions for setting up the Java development environment for the Student Management System project.

## Prerequisites

- Operating System: Windows, macOS, or Linux
- Administrator/root access (for installation)

## Step 1: Install JDK (Java Development Kit)

### For Windows:

1. **Download JDK:**
    - Visit: https://www.oracle.com/java/technologies/downloads/
    - Or use OpenJDK: https://adoptium.net/
    - Download JDK 11 or later (recommended: JDK 17 LTS)

2. **Install JDK:**
    - Run the installer (.exe file)
    - Follow installation wizard
    - Note the installation path (e.g., `C:\Program Files\Java\jdk-17`)

3. **Verify Installation:**
   ```cmd
   java -version
   javac -version
   ```

### For macOS:

1. **Using Homebrew (Recommended):**
   ```bash
   brew install openjdk@17
   ```

2. **Or Download from Oracle:**
    - Visit: https://www.oracle.com/java/technologies/downloads/
    - Download macOS installer (.dmg)
    - Install the package

3. **Verify Installation:**
   ```bash
   java -version
   javac -version
   ```

### For Linux (Ubuntu/Debian):

1. **Install OpenJDK:**
   ```bash
   sudo apt update
   sudo apt install openjdk-17-jdk
   ```

2. **Verify Installation:**
   ```bash
   java -version
   javac -version
   ```

## Step 2: Configure Environment Variables

### Windows:

1. **Set JAVA_HOME:**
    - Right-click "This PC" → Properties → Advanced System Settings
    - Click "Environment Variables"
    - Under "System Variables", click "New"
    - Variable name: `JAVA_HOME`
    - Variable value: `C:\Program Files\Java\jdk-17` (your JDK path)
    - Click OK

2. **Update PATH:**
    - Find "Path" in System Variables
    - Click "Edit"
    - Add: `%JAVA_HOME%\bin`
    - Click OK on all dialogs

3. **Verify:**
   ```cmd
   echo %JAVA_HOME%
   java -version
   ```

### macOS/Linux:

1. **Edit shell profile:**
   ```bash
   # For bash
   nano ~/.bashrc
   
   # For zsh
   nano ~/.zshrc
   ```

2. **Add these lines:**
   ```bash
   export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
   export PATH=$JAVA_HOME/bin:$PATH
   ```
   (Adjust path based on your installation)

3. **Reload profile:**
   ```bash
   source ~/.bashrc  # or source ~/.zshrc
   ```

4. **Verify:**
   ```bash
   echo $JAVA_HOME
   java -version
   ```

## Step 3: Verify Installation

### Check Java Components:

```bash
# Check Java Runtime Environment (JRE)
java -version

# Check Java Compiler (JDK)
javac -version

# Check Java Home
# Windows:
echo %JAVA_HOME%
# macOS/Linux:
echo $JAVA_HOME
```

**Expected Output:**
```
java version "17.0.x" 2023-xx-xx LTS
Java(TM) SE Runtime Environment (build 17.0.x+xx-xxx)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.x+xx-xxx, mixed mode, sharing)

javac 17.0.x
```

## Step 4: Compile and Run the Project

### Using Command Line:

1. **Navigate to project directory:**
   ```bash
   cd /path/to/JAVASYSTEM
   ```

2. **Compile the project:**
   ```bash
   javac -d out src/main/java/com/airtripe/studentmanagement/**/*.java
   ```

   Or compile individually:
   ```bash
   javac -d out src/main/java/com/airtripe/studentmanagement/Main.java
   ```

3. **Run the application:**
   ```bash
   java -cp out com.airtripe.studentmanagement.Main
   ```

### Using IDE (Recommended):

#### IntelliJ IDEA:

1. **Download:** https://www.jetbrains.com/idea/download/
2. **Install:** Follow installation wizard
3. **Open Project:**
    - File → Open → Select project folder
4. **Configure JDK:**
    - File → Project Structure → Project → SDK → Select JDK 17
5. **Run:**
    - Right-click `Main.java` → Run 'Main.main()'

#### Eclipse:

1. **Download:** https://www.eclipse.org/downloads/
2. **Install:** Extract and run Eclipse
3. **Open Project:**
    - File → Open Projects from File System → Select project folder
4. **Configure JDK:**
    - Window → Preferences → Java → Installed JREs → Add JDK
5. **Run:**
    - Right-click `Main.java` → Run As → Java Application

#### VS Code:

1. **Install VS Code:** https://code.visualstudio.com/
2. **Install Extensions:**
    - Java Extension Pack (by Microsoft)
3. **Open Project:**
    - File → Open Folder → Select project folder
4. **Run:**
    - Press F5 or click Run button

## Step 5: Test the Setup

### Create a Test File:

Create `Test.java`:
```java
public class Test {
    public static void main(String[] args) {
        System.out.println("Java is working!");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("Java Home: " + System.getProperty("java.home"));
    }
}
```

### Compile and Run:

```bash
javac Test.java
java Test
```

**Expected Output:**
```
Java is working!
Java Version: 17.0.x
Java Home: /path/to/jdk
```

## Step 6: Screenshot Requirements

Take screenshots of:

1. **Java Version:**
   ```bash
   java -version
   ```

2. **Successful Compilation:**
   ```bash
   javac -version
   ```

3. **Running the Application:**
    - Show the application running with menu displayed

4. **Environment Variables:**
    - Windows: System Properties → Environment Variables
    - macOS/Linux: Terminal showing `echo $JAVA_HOME`

## Troubleshooting

### Issue: "java: command not found"
**Solution:**
- Check PATH environment variable
- Ensure JDK bin directory is in PATH
- Restart terminal/command prompt

### Issue: "javac: command not found"
**Solution:**
- Install JDK (not just JRE)
- JRE doesn't include javac compiler

### Issue: "UnsupportedClassVersionError"
**Solution:**
- Ensure Java version matches compiled version
- Recompile with current Java version

### Issue: "Package does not exist"
**Solution:**
- Check package declarations in source files
- Ensure directory structure matches package structure
- Use `-d` flag when compiling to create proper directory structure




## Next Steps

After setup:
1. Review the project structure
2. Read JVM_Architecture_Report.md
3. Explore the codebase
4. Run the application
5. Test all features

---

**Java Version:** ___17.0.12___

**IDE Used:** Intellij



