# ☕ Advanced Java - Day 03: File Class, Java I/O Streams & Object Serialization

This folder contains my lecture notes and code examples from **Day 03 of Advanced Java**, focusing on file system operations via `java.io.File`, byte and character I/O streams, console/file reading and writing, and Object Serialization.

---

## 📚 Topics Covered

### 1. The `java.io.File` Class & File System Operations
* **Checking Existence & Types:** Using `.exists()`, `.isFile()`, and `.isDirectory()` to inspect files and folders.
* **Path Resolution:** Working with **Absolute Paths** (`E:/ICD125/IO/Demo.java`) vs. **Relative Paths** (`../ICD125/IO/Demo.java`).
* **Creating & Deleting:** Creating new files with `.createNewFile()`, creating directories with `.mkdir()`, and deleting files or empty folders with `.delete()`.
* **Renaming & Moving Files:** Renaming files or moving them across directories using `.renameTo(new File(...))`.
* 📖 **Lecture Note Examples:** `Q82 – Q89`

### 2. Standard Input/Output Streams (`System.in` & `System.out`)
* **Standard Streams:** Understanding `System.in` (`InputStream`) and `System.out` (`PrintStream`).
* **Console Output Formatting:** Writing bytes/characters using `System.out.write()`, formatted strings with `System.out.format()` / `System.out.printf()`, and flushing buffers with `System.out.flush()`.
* **Reading Raw Console Input:** Reading single character ASCII codes via `System.in.read()` vs. wrapping `System.in` inside a `Scanner`.
* 📖 **Lecture Note Examples:** `Q90 – Q93`

### 3. Reading Data: Byte Streams vs. Character Streams
* **Byte-by-Byte Reading (`FileInputStream`):** Reading raw byte codes from files until EOF (`-1`) and casting them to `char`.
* **Character-by-Character Reading (`FileReader`):** Reading text files directly using character streams.
* **Line-by-Line Reading (`BufferedReader`):** Wrapping `FileReader` or bridging `FileInputStream` via `InputStreamReader` into a `BufferedReader` to read full lines efficiently using `.readLine()` until `null`.
* **Console Input via `BufferedReader`:** Reading user strings from `System.in` and parsing numeric inputs (`Integer.parseInt(br.readLine())`).
* 📖 **Lecture Note Examples:** `Q94 – Q100`

### 4. Writing Data: Output Streams, Writers & `PrintWriter`
* **Byte-by-Byte Writing (`FileOutputStream`):** Copying/writing bytes to a destination file without needing manual flushing.
* **Character Writing & Appending (`FileWriter`):** Writing characters to a file (`new FileWriter("Demo.txt")`), appending data (`new FileWriter("Demo.txt", true)`), and managing `.flush()` and `.close()`.
* **Formatted & Auto-Flushing Output (`PrintWriter`):** Using `PrintWriter` for high-level methods (`.println()`, `.format()`) and enabling auto-flush (`new PrintWriter(stream, true)`) with `FileOutputStream` or appendable `FileWriter`.
* 📖 **Lecture Note Examples:** `Q101 – Q106`

### 5. Object Serialization & Deserialization
* **`NotSerializableException`:** Understanding why attempting to serialize an object without implementing the `Serializable` marker interface fails at runtime.
* **Serializing Objects (`ObjectOutputStream`):** Implementing `java.io.Serializable` and saving object state to a `.ser` file using `oos.writeObject()`.
* **Deserializing Objects (`ObjectInputStream`):** Reconstructing objects from a `.ser` file using `ois.readObject()` and handling `ClassNotFoundException`.
* **The `transient` Keyword:** Excluding sensitive or non-serializable fields (e.g., `transient double age`) from serialization so they revert to default values (`0.0`) upon deserialization.
* 📖 **Lecture Note Examples:** `Q107 – Q112`

### 6. Serialization with Inheritance Rules
* **Non-Serializable Superclass (`class B extends A implements Serializable`):** When a subclass is `Serializable` but its parent class is not, the parent class's instance variables are **not** serialized.
* **No-Arg Constructor Requirement During Deserialization:** During deserialization, the JVM invokes the **no-argument constructor** of the non-serializable parent class:
  * If the parent has a default or explicit no-arg constructor (`A()`), that constructor runs and initializes parent fields (`a = 0` or `a = 19999`).
  * If the parent only defines a parameterized constructor (`A(int i)`) without a no-arg constructor, deserialization throws an **`InvalidClassException`**.
* 📖 **Lecture Note Examples:** `Q113 – Q116`

---

## 🛠️ Tech Stack & Tools
* **Language:** Java (`java.io`, `java.util`)
* **Tools:** Geany
