# MediTrack – Java Healthcare Management System

MediTrack is a console-based healthcare management system built in Java.
The project is designed to demonstrate **strong object-oriented design,
clean architecture, file persistence, and modern Java features** through
a real-world medical domain use case.

---

## 📌 What This Project Does

MediTrack allows users to:
- Manage doctors and patients
- Schedule, confirm, and cancel appointments
- Generate medical bills with tax calculations
- Persist data using CSV files
- Analyze system data using Java Streams

The application follows a **menu-driven CLI** approach and focuses on
**code quality, design principles, and extensibility**.

---

## 🧠 Core Concepts Demonstrated

### Object-Oriented Programming
- **Encapsulation**  
  All domain entities use private fields with controlled access via getters/setters.

- **Inheritance**  
  `Doctor` and `Patient` extend a common `Person` base class.

- **Polymorphism**
    - Overloaded search methods in services
    - Overridden billing logic through factory-created bill types

- **Abstraction**
    - Abstract base classes for shared behavior
    - Interfaces (`Searchable`, `Payable`) for loose coupling

---

### Advanced OOP Features
- **Deep Cloning**
    - `Patient` and `Appointment` implement `Cloneable`
    - Nested objects are cloned to avoid shared references

- **Immutability**
    - `BillSummary` is immutable (final fields, no setters)

- **Enums**
    - `Specialization`
    - `AppointmentStatus`
    - `BillType`
      Used instead of raw strings for type safety

- **Static Initialization**
    - Application constants
    - ID counter initialization

---

## 🏗️ Design Patterns Used

- **Singleton**
    - `IdGenerator` ensures unique IDs using `AtomicInteger`

- **Factory Pattern**
    - `BillFactory` creates appropriate bill objects
    - Billing logic is decoupled from main application flow

- **Generic Programming**
    - `DataStore<T>` provides reusable, type-safe storage

---

## ⚙️ Java 8+ Features

- **Streams & Lambdas**
    - Appointment analytics
    - Doctor statistics by specialization
    - Average consultation fee calculation

- **Functional Programming**
    - Predicates and comparators in search operations

---

## 💾 File I/O & Persistence

- CSV-based persistence for:
    - Doctors
    - Patients
    - Appointments
- Implemented using **try-with-resources**
- Handles:
    - Empty files
    - Missing CSV files
    - Safe reload on startup
- Automatic save on create/update/delete actions

---

## ▶️ Running the Project

### Compile
```bash
javac -d bin -sourcepath src/main/java src/main/java/com/airtribe/meditrack/**/*.java
```

### Run Application
```bash
java -cp bin com.airtribe.meditrack.Main
```

### Run Manual Tests
```bash
java -cp bin com.airtribe.meditrack.test.TestRunner
```

---

## 📋 Main Features by Module

### Doctor Management
- Create and list doctors
- Search by ID, name, or specialization
- Analytics using streams

### Patient Management
- Full CRUD operations
- Validation via centralized validator

### Appointment Management
- Create appointments
- Confirm on billing
- Cancel appointments
- Status tracked via enum

### Billing System
- Bill generation using Factory Pattern
- Tax calculation via constants
- Immutable bill summary output

### Analytics
- Appointments per doctor
- Confirmed appointment count
- Average consultation fee
- Doctors grouped by specialization

---

## 📁 Project Structure Overview

- `entity` – Core domain models
- `service` – Business logic
- `util` – Utilities (CSV, date, validation, ID generation)
- `exception` – Custom exceptions
- `constants` – Application-wide constants
- `interface` – Abstractions and contracts
- `test` – Manual test runner
- `docs` – Project documentation

---

## 📚 Documentation

Detailed documentation is available in the `docs/` folder:
- `Setup_Instructions.md`
- `JVM_Report.md`
- `Design_Decisions.md`

---

## ✅ Requirement Coverage Summary

✔ JVM setup and internals  
✔ Complete OOP implementation  
✔ Advanced OOP concepts  
✔ Design patterns  
✔ Java Streams & Lambdas  
✔ CSV persistence  
✔ Manual testing  
✔ Clean package structure

---