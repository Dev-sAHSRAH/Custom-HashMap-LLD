# Custom HashMap Implementation (LLD)

## 📌 Overview

This project implements a custom HashMap in Java using **separate chaining (linked list)** for collision handling.
It also includes a **thread-safe version** to demonstrate concurrency handling.

---

## ⚙️ Features

* Generic implementation (`<K, V>`)
* Supports `put`, `get`, and `remove`
* Handles collisions using linked lists
* Dynamic resizing (rehashing)
* Head insertion for O(1) insert
* Thread-safe version using synchronization
* Covers collision, resizing, and concurrency test cases

---

## 📊 Load Factor

* Uses **0.75 load factor**
* Same default as:
  → Java HashMap

### Why 0.75?

* Balances memory usage and performance
* Keeps bucket size small (≈ constant)
* Avoids frequent resizing

---

## 🧠 Internal Working

* Uses an array of buckets
* Each bucket stores a linked list of nodes
* Index calculated using:

  ```
  hashCode() % capacity
  ```
* Rehash triggered when:

  ```
  size > loadFactor × capacity
  ```

---

## 🔐 Thread-Safe Version

Implemented using method-level synchronization.

### Guarantees

* Prevents race conditions
* Ensures consistency during:

    * Insert (`put`)
    * Delete (`remove`)
    * Resize (`rehash`)

### Limitation

* Single lock → not scalable under high concurrency

👉 Production alternative:
→ ConcurrentHashMap

---

## 🏗️ Design Decisions (LLD Perspective)

### 1️⃣ Collision Handling

* Used **separate chaining (linked list)**

**Why?**

* Simple and effective for low collision scenarios

**Trade-off**

* Worst-case time complexity: O(n)

👉 Improvement:

* Treeify buckets (Red-Black Tree) for O(log n)

---

### 2️⃣ Load Factor = 0.75

* Matches Java’s default implementation

**Why?**

* Maintains a balance between performance and memory

---

### 3️⃣ Resizing Strategy

* Capacity doubles when:

  ```
  size > loadFactor × capacity
  ```

**Why?**

* Keeps operations O(1) on average

**Trade-off**

* Rehash is O(n), but amortized O(1)

---

### 4️⃣ Insertion Strategy

* Insert at the **head of the linked list**

**Why?**

* O(1) insertion
* Avoids traversal

---

### 5️⃣ Thread Safety

* Used **method-level synchronization**

**Why?**

* Simplicity and correctness

**Trade-off**

* Reduced concurrency

---

### 6️⃣ Generic Design

* Implemented using `<K, V>`

**Why?**

* Reusable and aligns with standard library design

---

## ⏱️ Time Complexity

| Operation | Average | Worst Case |
| --------- | ------- | ---------- |
| put       | O(1)    | O(n)       |
| get       | O(1)    | O(n)       |
| remove    | O(1)    | O(n)       |

---

## 🧪 Testing

### ✅ Functional Tests

* Insert, update, delete
* Collision handling (`"Aa"` vs `"BB"`)
* Rehashing behavior

### ✅ Concurrency Tests

* Multiple writer threads
* Parallel reads
* Consistency verification

---

## 📦 Project Structure

```
HashMap-LLD/
 ├── src/
 │    ├── CustomHashMap.java
 │    ├── ThreadSafeHashMap.java
 │    ├── Main.java
 ├── .gitignore
```

---

## 🚀 Future Improvements

* Treeify buckets (like Java 8 HashMap)
* Bucket-level locking (better concurrency)
* Lock striping / lock-free reads
* Iterator support
* Better hash distribution

---

## 🎯 Key Takeaways

* Demonstrates strong understanding of hashing, collisions, and resizing
* Shows trade-offs between simplicity and scalability
* Explains difference between single-threaded and concurrent design
* Mirrors real-world system design principles

---

## 🧠 Interview Summary

> Designed a HashMap using separate chaining with a 0.75 load factor, achieving O(1) average complexity, and explored trade-offs in collision handling, resizing, and thread safety.

---

## ❓ Important Questions (Deep Dive)

### 1️⃣ Why must HashMap capacity be a power of 2?

* Enables fast index calculation using:

  ```
  index = hash & (n - 1)
  ```
* Avoids expensive modulo operation
* Ensures uniform distribution of keys

---

### 2️⃣ Why do we use `(h ^ (h >>> 16))` in hashing?

* HashMap uses only lower bits for indexing
* High bits would otherwise be ignored
* XOR spreads high bits into low bits → reduces collisions

---

### 3️⃣ How does `tableSizeFor(cap)` work?

* Finds the **next power of 2 ≥ cap**
* Uses bit manipulation:

    * Converts number to all 1s (e.g., 1010 → 1111)
    * Adds 1 → next power of 2
* Ensures compatibility with efficient hashing

---
