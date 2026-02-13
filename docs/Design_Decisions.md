# Design Decisions – MediTrack Project

## 1. Introduction
This document explains the key design decisions taken while building the MediTrack application.
The goal was to create a clean, modular, extensible, and maintainable Java application
while demonstrating core and advanced OOP concepts.

---

## 2. Package Structure Design

The project follows a layered package structure:

- `entity` – Domain models (Doctor, Patient, Appointment, Bill)
- `service` – Business logic and operations
- `util` – Reusable utility classes
- `exception` – Custom exceptions
- `interface` – Contracts (Searchable, Payable)
- `constants` – Application-wide constants
- `test` – Manual test runner

### Why?
- Separation of concerns
- Easier debugging and testing
- Scalable structure for future features

---

## 3. Entity Design Decisions

### 3.1 Person → Doctor & Patient (Inheritance)

A base `Person` class was introduced to hold common attributes:
- id
- name
- phone

`Doctor` and `Patient` extend `Person`.

**Reason:**
- Avoids code duplication
- Demonstrates inheritance
- Makes future extensions easier

---

### 3.2 Use of Enums

Enums were used instead of strings:
- `Doctor.Specialization`
- `AppointmentStatus`

**Reason:**
- Type safety
- Prevents invalid values
- Improves readability and maintainability

---

### 3.3 Immutability – BillSummary

`BillSummary` is designed as an immutable class:
- All fields are `final`
- No setters
- Values set only via constructor

**Reason:**
- Thread-safe
- Prevents accidental modification
- Suitable for financial data

---

## 4. Service Layer Design

Each service manages its own domain:

- `DoctorService`
- `PatientService`
- `AppointmentService`

### Why?
- Encapsulates business logic
- Keeps `Main` class lightweight
- Follows single responsibility principle

---

## 5. Generic DataStore<T>

A generic `DataStore<T>` was introduced to manage collections.

**Reason:**
- Avoids repeated `ArrayList` logic
- Demonstrates generics
- Centralized data handling

---

## 6. equals() and hashCode()

Entities like `Doctor`, `Patient`, and `Appointment` override
`equals()` and `hashCode()` using ID-based identity.

**Reason:**
- Required for collections (`HashMap`, `Set`)
- Prevents duplicate entities
- Ensures logical equality

---

## 7. Cloning Strategy (Deep Copy)

`Patient` and `Appointment` implement `Cloneable`.

- Nested objects are cloned explicitly
- Immutable objects (LocalDateTime) are reused

**Reason:**
- Demonstrates deep vs shallow copy
- Prevents shared references
- Required by rubric

---

## 8. CSV Persistence

CSV files are used for persistence:
- Doctors
- Patients
- Appointments

### Design Choices:
- Load data at startup
- Save automatically after create/update/delete
- Handle empty or missing files gracefully

**Reason:**
- Simple persistence without databases
- Demonstrates file I/O and exception handling
- Easy to inspect and debug

---

## 9. Design Patterns Used

### 9.1 Singleton – IdGenerator
- Ensures unique IDs across application
- Uses AtomicInteger for thread safety

### 9.2 Factory – BillFactory
- Centralizes bill creation
- Enables future billing strategies (insurance, discount, etc.)

**Reason:**
- Loose coupling
- Open for extension, closed for modification

---

## 10. Java Streams & Analytics

Streams are used for:
- Average consultation fee
- Doctors grouped by specialization
- Appointments per doctor
- Filtering by appointment status

**Reason:**
- Cleaner and declarative code
- Demonstrates modern Java features
- Improves readability

---

## 11. Exception Handling Strategy

Custom exceptions:
- `InvalidDataException`
- `AppointmentNotFoundException`

Used to:
- Separate error logic from business logic
- Improve readability
- Provide meaningful error messages

---

## 12. Main Class Responsibility

`Main.java` handles:
- Menu display
- User input
- Delegation to services

**Design Rule:**
- No business logic inside `Main`
- Acts only as a controller

---

## 13. Conclusion

The MediTrack project was designed with:
- Strong OOP principles
- Clean architecture
- Extensibility in mind

Each design decision aligns with real-world Java application standards
and fulfills the learning objectives of the project.
