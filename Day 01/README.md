# ☕ Advanced Java

This folder contains my lecture notes and code examples from **Day 01 of Advanced Java**, focusing on Java's Exception Handling mechanisms, JVM behavior, exception hierarchy, and best practices for building resilient applications.

---

## 📅 Day 01: Exception Handling

Focuses on Java's Exception Handling mechanisms, JVM behavior, exception hierarchy, and best practices for building resilient applications.

### 1. Introduction to Errors and Exceptions
* **Compile-time Errors vs. Runtime Errors:** Understanding syntax/type-checking errors caught by `javac` versus unexpected failures occurring during program execution.
* **What is an Exception?** An unwanted or unexpected event that disrupts the normal flow of a program's instructions.
* **Examples of Runtime Exceptions:** `ArithmeticException`, `NullPointerException`, `ArrayIndexOutOfBoundsException`, `NumberFormatException`.
* **Importance of Exception Handling:** Preventing abrupt program termination and maintaining graceful application recovery.
* 📖 **Lecture Note Examples:** `Q1 – Q10`

### 2. How Java Handles Exceptions
* **Default Exception Handler:** How the JVM terminates the program and prints exception details if the developer does not handle it.
* **JVM's Exception Handling Mechanism:** Creating an exception object containing the name, description, and current state (stack trace) of the program.
* **Exception Propagation:** How an unhandled exception moves up the call stack from the called method to the caller method.
* **Stack Trace:** Reading and analyzing the execution call stack (`printStackTrace()`) to locate the exact line of failure.
* 📖 **Lecture Note Examples:** `Q11`, `Q28 – Q29`

### 3. `try-catch` Mechanism
* **`try` block:** Enclosing risky code that might throw an exception.
* **`catch` block:** Defining the recovery/handling logic when a specific exception occurs.
* **Exception Object:** Accessing exception details (`getMessage()`, `toString()`, `printStackTrace()`) inside the `catch` block.
* **Handling Different Exceptions:** Writing targeted handling routines for distinct runtime failures.
* **Data Validation vs. Exception Handling:** Using conditional checks (`if-else`) for predictable user input errors versus `try-catch` for unforeseen runtime anomalies.
* 📖 **Lecture Note Examples:** `Q12 – Q19`

### 4. Exception Handling Rules
* **Execution Flow of `try-catch`:** Understanding normal execution vs. execution when an exception occurs inside or outside the `try` block.
* **Variable Initialization & Definite Assignment:** Compiler rules regarding local variables initialized inside `try` blocks and accessed afterward.
* **`final` Variables and Exception Handling:** Reassignment restrictions when dealing with `final` variables across `try` and `catch` scopes.
* 📖 **Lecture Note Examples:** `Q20 – Q24`

### 5. Exception Class Hierarchy
* **`Throwable`:** The root class of all errors and exceptions in Java (`java.lang.Throwable`).
* **`Error`:** Serious system-level issues that applications should not try to catch (e.g., `OutOfMemoryError`, `StackOverflowError`).
* **`Exception`:** Conditions that a reasonable application might want to catch and recover from.
* **`RuntimeException`:** Unchecked exceptions caused by programming flaws.
* **Inheritance Hierarchy:** Understanding the parent-child relationships across `Object` ➔ `Throwable` ➔ `Exception` / `Error`.
* 📖 **Lecture Note Examples:** `Q24 – Q27`

### 6. Multiple Catch Blocks (Catch Ladder)
* **Catching Multiple Exceptions:** Using sequential `catch` blocks to handle different exception types from a single `try` block.
* **Exception Hierarchy & Catch Order:** Ordering `catch` blocks from most specific (child) to most general (parent) to avoid unreachable code compile errors.
* **Multi-catch (`|`):** Catching multiple unrelated exceptions in a single `catch` block (Java 7+ feature).
* 📖 **Lecture Note Examples:** `Q30 – Q36`

### 7. Checked vs. Unchecked Exceptions
* **Checked Exceptions (Compile-time):** Exceptions checked at compile time that must be either caught or declared (e.g., `IOException`, `SQLException`, `ClassNotFoundException`).
* **Unchecked Exceptions (Runtime):** Subclasses of `RuntimeException` and `Error` that are not checked by the compiler.
* **`throws` Keyword:** Delegating exception-handling responsibility to the caller method.
* **Handling Checked Exceptions:** Choosing between `try-catch` and `throws` depending on the application layer.
* 📖 **Lecture Note Examples:** `Q37 – Q40`

### 8. Exception Handling in Practical Applications
* **Exception Handling in JDBC:** Managing `SQLException` and database connectivity failures safely.
* **Exception Propagation Through Methods:** Designing clean error propagation across multi-layered applications.
* **`finally` Block:** Executing guaranteed cleanup code regardless of whether an exception is thrown or caught.
* **Resource Handling:** Properly closing database connections, scanners, and streams to prevent memory/resource leaks.
* 📖 **Lecture Note Examples:** `Q41 – Q42` and related lecture examples

---

## 🛠️ Tech Stack & Tools
* **Language:** Java
* **Tools:** Geany 
