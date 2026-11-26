# ☕ Advanced Java - Day 02: Autoboxing, Auto-unboxing & Strings

This folder contains my lecture notes and code examples from **Day 02 of Advanced Java**, focusing on automatic conversions between primitive data types and Wrapper classes (introduced in JDK 5), type-casting rules with wrappers, and how Java manages `String` objects in memory.

---

## 📚 Topics Covered

### 1. Autoboxing & Auto-unboxing Fundamentals
* **Autoboxing:** Automatic conversion of a primitive type (e.g., `int`, `double`) into its corresponding Wrapper class object (`Integer`, `Double`).
* **Auto-unboxing:** Automatic conversion of a Wrapper class object back into its corresponding primitive type.
* 📖 **Lecture Note Examples:** `Q64 – Q65`

### 2. Autoboxing Scenarios (Cases I – IV)
* **Assignment (`Case I`):** Assigning a primitive value directly to a Wrapper reference (`Double dob = d;`).
* **Method Calling (`Case II`):** Passing a primitive argument to a method expecting a Wrapper parameter.
* **Return Type (`Case III`):** Returning a primitive value from a method whose return type is a Wrapper class.
* **Collections & Generics (`Case IV`):** Using Wrapper classes in `ArrayList<Integer>` since Java collections cannot store primitive types directly.
* 📖 **Lecture Note Examples:** `Q66 – Q69`

### 3. Auto-unboxing Scenarios (Cases V – VIII)
* **Assignment (`Case V`):** Assigning a Wrapper object directly to a primitive variable (`double d = dob;`).
* **Method Calling (`Case VI`):** Passing a Wrapper object into a method expecting a primitive parameter.
* **Return & Conversion (`Case VII`):** Returning a primitive value from a method with a Wrapper return type (autoboxing on return).
* **Arithmetic Operations (`Case VIII`):** Performing math operations directly on Wrapper objects (`dob + d`), where Java automatically unboxes the object first.
* 📖 **Lecture Note Examples:** `Q70 – Q73`

### 4. Wrapper Class Casting & Conversion Rules (Cases IX – X)
* **No Sibling Casting (`Case IX`):** Unlike primitives (`double` and `int`), Wrapper classes like `Integer` and `Double` are sibling classes under `Number` and cannot be assigned or cast to each other.
* **Wider Conversion with Unboxing (`Case X`):** Assigning an `Integer` object to a primitive `double` works (`Integer` ➔ `int` via unboxing ➔ `double` via widening), whereas assigning an `int` to a `Double` object fails.
* 📖 **Lecture Note Examples:** `Q74 – Q75`

### 5. Java Strings, String Pool & Immutability
* **Strings as Objects:** Understanding how `String` behaves as a reference type in Java.
* **String Constant Pool (SCP):** Memory optimization where string literals (`"abc"`) share the same reference (`==` returns `true`), whereas `new String("abc")` allocates a separate object on the heap (`==` returns `false`).
* **String Immutability:** `String` objects cannot be modified after creation; methods like `.concat()`, `.trim()`, and `.toUpperCase()` return a **new** `String` object rather than altering the original.
* **Method Chaining & Length:** Chaining string operations (`name.trim().toUpperCase()`) and distinguishing `String.length()` (method) from `array.length` (property).
* 📖 **Lecture Note Examples:** `Q76 – Q81`

---

## 🛠️ Tech Stack & Tools
* **Language:** Java
* **IDE:** IntelliJ IDEA
