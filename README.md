
# Assignment 2 - Advanced Programming Languages

## Part 1: Analyzing Syntax and Semantics

### Overview
In this section, small programs were written in Python, JavaScript, and C++ that calculate the sum of an array. Each was modified to introduce intentional **syntax errors**, and the resulting compiler/interpreter error messages were observed and analyzed. The goal was to compare how each language handles syntax errors differently.

### Key Findings
- **Python**: Very descriptive error messages (e.g., "expected ':'"). The interpreter stops execution immediately until the error is corrected.  
- **JavaScript**: Provides shorter, less descriptive error messages (e.g., "Unexpected token ')'"). The engine halts before execution.  
- **C++**: Compiler continues parsing and produces multiple cascading error messages for one mistake (e.g., "missing terminating '"' character"), giving more feedback but sometimes overwhelming.  

---

## Part 2: Memory Management

### Overview
Three small programs were implemented in **Rust**, **Java**, and **C++** to illustrate different memory management strategies. Each language demonstrates unique approaches to allocation, freeing, and error handling.

### Rust
- Uses **ownership and borrowing** to enforce safe memory usage.  
- Memory is freed automatically at the end of scope (deterministic via `Drop`).  
- Dangling pointers and use-after-free are prevented at compile time.  
- Leaks are rare, only possible with `Rc` cycles or `mem::forget`.  

### Java
- Uses **automatic garbage collection (GC)** to reclaim unreachable objects.  
- No manual free is required; GC runs periodically or when under memory pressure.  
- Logical leaks can occur when references remain in long-lived structures.  
- Example: A global list (`globalCache`) that holds objects prevents them from being freed.  

### C++
- Requires **manual memory management** with `new`/`delete` or `new[]`/`delete[]`.  
- Leaks occur if memory is not freed, and dangling pointers may appear if freed memory is accessed.  
- **Smart pointers** (`unique_ptr`, `shared_ptr`, `weak_ptr`) improve safety by encoding ownership.  
- RAII (Resource Acquisition Is Initialization) ensures deterministic cleanup.  

---

## Memory Profiling

### Tools Used
- **Java**: VisualVM (bundled with JDK) to profile heap usage. It showed that unreachable objects were reclaimed after GC, while `globalCache` references remained, simulating a leak.  
- **C++**: Dr. Memory (Windows) or Valgrind (Linux) to detect leaks and invalid memory access. Forgetting `delete[]` produced leak warnings. Using `unique_ptr` prevented leaks.  
- **Rust**: No leaks detected in safe code. Profiling confirmed that memory is freed deterministically when variables go out of scope. Unsafe constructs could create leaks, but were not used here.  

### Observations
- Rust guarantees memory safety at compile time with zero-cost abstractions.  
- Java hides memory management complexity but can suffer from GC pauses and logical leaks.  
- C++ offers the most control but is prone to human error if smart pointers are not used.  

---

## Running the Programs

### Python
```bash
python3 part1_python.py
python3 part2_py.py
```

### JavaScript
```bash
node part1_jscript.js
node part2_jscript.js
```

### C++
```bash
g++ part1_cpp.cpp -o part1.exe
.\part1.exe

g++ part2_cpp_mem.cpp -std=c++17 -O2 -o part2_cpp.exe
.\part2_cpp.exe
```

### Java
```bash
javac Part2Java.java
java Part2Java
```

### Rust
```bash
rustc part2_rust.rs -O -o part2_rust.exe
.\part2_rust.exe
```

---

## Conclusion
- Python and JavaScript detect syntax errors before execution, but Python provides clearer diagnostics. C++ reports multiple errors due to continued parsing.  
- Memory management differs significantly:  
  - Rust ensures safety through ownership and borrowing.  
  - Java relies on garbage collection.  
  - C++ requires manual freeing unless using smart pointers.  
- Profiling tools confirmed theoretical behavior: Rust avoids leaks in safe code, Java’s GC works but logical leaks remain, and C++ requires explicit cleanup to avoid leaks and dangling pointers.
