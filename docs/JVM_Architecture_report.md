# JVM Architecture Report

## 1. Overview
The **Java Virtual Machine (JVM)** is the runtime environment that executes Java bytecode.  
It enables platform independence — the principle of **“Write Once, Run Anywhere.”**

---
##  Diagram

![](img.png)



## 2. Major Components

###  Class Loader Subsystem
It is mainly responsible for three activities.


**1.Loading**: Reads class files and stores class metadata in the Method Area.
Creates a Class object in the heap representing the loaded class.

**2.Linking**: Responsible for preparing the loaded class for execution. It includes three steps:

- .Verification: Ensures the bytecode follows JVM rules and is safe to execute.
- Preparation: Allocates memory for static variables and assigns default values.
- Resolution: Converts symbolic references into direct references in memory.
-
**3.Initialization**: Assigns actual values to static variables.
Executes static blocks defined in the clas

### JVM Memory Areas
| Memory Area              | Purpose |
|--------------------------|----------|
| **Method Area**          | Stores class structure, static variables, constants. |
| **Heap Area**            | Stores objects and arrays created during runtime. |
| **Stack area**           | Each thread has its own runtime stack; stores method calls, local variables in stack frames. Destroyed when the thread ends. |
| **Program Counter (PC)** | Hold the address of the currently executing instruction for each thread |
| **Native Method Stack**  | Each thread has a separate stack for native method execution. |

### z️ Execution Engine
- **Interpreter:** executes bytecode line by line.
- **JIT (Just-In-Time Compiler):** converts frequently executed bytecode into native machine code for better speed.
- **Garbage Collector:** automatically frees unused memory in the heap.

---

## 3. Bytecode Execution Flow
1. Source Code → `javac` → Bytecode (`.class`)
2. Class Loader loads it into the JVM
3. Bytecode is verified and prepared
4. Execution Engine interprets or compiles it
5. Output is produced through OS calls

---

## 4. JIT Compiler vs Interpreter
| Feature | Interpreter | JIT Compiler |
|----------|--------------|--------------|
| Execution | Line by line | Converts sections to native code |
| Speed | Slower | Faster after initial compilation |
| Memory Use | Low | Higher |
| When Used | For quick start | For repeated methods |

---

## 5. Write Once, Run Anywhere
Java code compiles to **platform-independent bytecode**, which can run on any system having a JVM.  
This makes Java portable and cross-platform.

---


