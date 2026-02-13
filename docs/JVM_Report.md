# JVM Report – MediTrack Project

## 1. Introduction
The Java Virtual Machine (JVM) is the core component that allows Java programs to be platform-independent.
It executes Java bytecode and manages memory, threads, and runtime execution.

This report explains the internal architecture of the JVM and how it enables the principle:
**“Write Once, Run Anywhere.”**

---

## 2. JVM Architecture Overview

The JVM consists of three major subsystems:
1. Class Loader
2. Runtime Data Areas
3. Execution Engine

---

## 3. Class Loader Subsystem

The Class Loader is responsible for loading `.class` files into memory at runtime.

### Types of Class Loaders:
- **Bootstrap Class Loader**  
  Loads core Java classes (`java.lang`, `java.util`)

- **Extension Class Loader**  
  Loads classes from extension libraries

- **Application Class Loader**  
  Loads user-defined classes (e.g., `com.airtribe.meditrack.*`)

### Class Loading Phases:
1. Loading
2. Linking (Verification, Preparation, Resolution)
3. Initialization

---

## 4. Runtime Data Areas

These are memory areas used by the JVM during execution.

### 4.1 Heap
- Stores objects and instance variables
- Shared across all threads
- Managed by Garbage Collector
- Example: `Doctor`, `Patient`, `Appointment` objects

### 4.2 Stack
- One stack per thread
- Stores method calls, local variables, and references
- Removed automatically when method execution ends

### 4.3 Method Area
- Stores class-level metadata
- Includes static variables, method bytecode, and runtime constants

### 4.4 Program Counter (PC) Register
- Holds the address of the currently executing instruction
- Each thread has its own PC register

### 4.5 Native Method Stack
- Used for native (non-Java) methods written in C/C++

---

## 5. Execution Engine

The Execution Engine is responsible for executing bytecode.

### Components:
- **Interpreter**  
  Executes bytecode line-by-line  
  Slower but starts execution quickly

- **JIT Compiler (Just-In-Time)**  
  Converts frequently executed bytecode into native machine code  
  Improves performance significantly

- **Garbage Collector (GC)**  
  Automatically frees unused objects from heap memory

---

## 6. JIT Compiler vs Interpreter

| Interpreter | JIT Compiler |
|------------|-------------|
| Executes line-by-line | Compiles to native code |
| Slower | Faster |
| Low memory usage | Optimized performance |

The JVM uses both to balance startup time and performance.

---

## 7. Write Once, Run Anywhere (WORA)

Java source code is compiled into **platform-independent bytecode**.
Each operating system has its own JVM implementation that understands this bytecode.

As a result:
- Same `.class` file runs on Windows, Linux, macOS
- No recompilation needed

This principle enables Java’s portability.

---

## 8. JVM Usage in MediTrack

- Heap stores entities like `Doctor`, `Patient`, `Appointment`
- Stack manages method calls in services (`DoctorService`, `AppointmentService`)
- Class Loader loads project packages dynamically
- Garbage Collector manages unused objects automatically

---

## 9. Conclusion

The JVM abstracts hardware and OS differences, manages memory efficiently, and ensures secure execution.
Understanding JVM internals is essential for building scalable and high-performance Java applications like MediTrack.
