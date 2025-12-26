# 🧠 Memory Management Simulator with Fragmentation Analysis

An intermediate-level Operating Systems project implementing dynamic memory allocation techniques with fragmentation analysis.

## 📋 Project Overview

This project simulates a memory management system that demonstrates:
- **Dynamic memory allocation** using three different algorithms
- **Memory fragmentation** (internal and external)
- **Real-time memory visualization**
- **Interactive menu-driven interface**

## 🎯 Key Features

### ✅ Core Features
- Fixed total memory size (user-defined)
- Variable-sized process allocation
- Three allocation strategies:
  - **First Fit**: Allocate the first block large enough
  - **Best Fit**: Allocate the smallest block that fits
  - **Worst Fit**: Allocate the largest available block
- Memory deallocation with automatic block merging
- Internal fragmentation calculation
- External fragmentation calculation
- Visual memory map (text-based)

## 📚 System Architecture

### Data Structures

#### Block Class
```java
- startAddress: int     // Starting address of memory block
- size: int            // Size of the block
- allocated: boolean   // Allocation status
- processId: int      // Process ID if allocated
```

#### MemoryManager Class
```
Manages:
- List of memory blocks
- Allocation algorithms (First Fit, Best Fit, Worst Fit)
- Memory deallocation
- Block merging
- Fragmentation calculations
```

#### MemoryVisualizer Class
```
Displays:
- Memory map table
- Visual memory bars
- Fragmentation analysis
- Memory statistics
- Allocated processes
```

## 🧮 Allocation Algorithms

### 1️⃣ First Fit Algorithm
```
Search from beginning
Find first free block >= process size
Allocate to that block
Split if remaining space > 0
```

### 2️⃣ Best Fit Algorithm
```
Search all free blocks
Find smallest block >= process size
Allocate to that block
Split if remaining space > 0
```

### 3️⃣ Worst Fit Algorithm
```
Search all free blocks
Find largest free block >= process size
Allocate to that block
Split if remaining space > 0
```

## 💥 Fragmentation Calculation

### External Fragmentation
```
External Frag = Total Free Memory - Largest Free Block
```

### Internal Fragmentation
```
Internal Frag = Allocated Block Size - Process Size
(Minimized in this implementation through exact block splitting)
```

## 🚀 How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line/terminal access

### Compilation
```bash
cd d:\MemTrack
javac -d bin src\com\memtrack\*.java
```

### Running the Program
```bash
cd d:\MemTrack
java -cp bin com.memtrack.Main
```

## 📖 Usage Guide

### Main Menu Options

1. **Allocate Memory**
   - Enter process size
   - System uses selected allocation strategy
   - Shows allocation details

2. **Deallocate Memory**
   - Lists all allocated processes
   - Enter process ID to deallocate
   - Automatic block merging occurs

3. **Change Allocation Strategy**
   - Switch between First Fit, Best Fit, and Worst Fit

4. **View Memory Map**
   - Displays formatted table of all blocks
   - Shows start, end, size, status, and process ID

5. **View Visual Memory**
   - ASCII art visualization of memory
   - █ = Allocated | ░ = Free

6. **View Fragmentation Analysis**
   - Total free memory
   - Largest free block
   - External fragmentation
   - Fragmentation ratio

7. **View Memory Statistics**
   - Total allocated/free memory
   - Memory utilization percentage
   - Block counts

8. **View Complete Summary**
   - Comprehensive report of all statistics

9. **About Project**
   - Project information and features

## 📊 Example Session

```
Enter total memory size: 1000
✅ Memory initialized with 1000 units

Allocate P1 (400 units) using First Fit
Allocate P2 (300 units) using First Fit
Allocate P3 (200 units) using First Fit

Memory Map:
[0-399]      400  Allocated  P1
[400-699]    300  Allocated  P2
[700-899]    200  Allocated  P3
[900-999]    100  Free       ---

Deallocate P2

Memory Map (after merging):
[0-399]      400  Allocated  P1
[400-899]    500  Free       ---
[900-999]    100  Allocated  P3

Fragmentation:
- External: 400 units (largest free block is 500)
- Total free: 500 units
```

## 📝 Project Structure

```
MemTrack/
├── src/
│   └── com/memtrack/
│       ├── Block.java           # Memory block representation
│       ├── MemoryManager.java    # Core memory management logic
│       ├── MemoryVisualizer.java # Display and visualization
│       └── Main.java             # Menu-driven interface
├── bin/                          # Compiled class files
└── README.md                     # This file
```

## 🎓 Learning Concepts

This project covers:
- **Memory Management**: Understanding memory blocks and allocation
- **Data Structures**: Lists, arrays for block management
- **Algorithms**: Search, sort, merge operations
- **Operating Systems**: Memory allocation strategies
- **Fragmentation**: Internal vs External fragmentation
- **Object-Oriented Design**: Classes, encapsulation, abstraction

## 🔍 Key Implementation Details

### Block Merging Algorithm
```java
When a process is deallocated:
1. Mark block as free
2. Check if adjacent blocks are free
3. Merge adjacent free blocks into one
4. Repeat until no adjacent free blocks
```

### Allocation Process
```java
1. Find suitable block based on algorithm
2. Split block if larger than process size
3. Mark allocated portion as used
4. Assign process ID
5. Return process ID to user
```

## 💡 Interesting Observations

1. **First Fit** - Fast, but tends to fragment quickly
2. **Best Fit** - Slower, but better memory utilization
3. **Worst Fit** - Balances speed and fragmentation
4. **Block Merging** - Essential to reduce fragmentation

## 🐛 Testing Tips

- Try different allocation sizes to see fragmentation
- Compare different strategies with same operations
- Deallocate middle processes to see merging
- Allocate many small processes then deallocate

## 📈 Future Enhancements

- Buddy allocation algorithm
- First-Fit Decreasing (FFD)
- Paging and segmentation
- GUI interface
- Performance metrics
- Simulation replay feature

## 📄 Report Outline

For academic submission, include:
1. **Introduction** - Memory management concepts
2. **System Design** - Architecture and data structures
3. **Implementation** - Algorithm details with code
4. **Fragmentation Analysis** - Calculations and examples
5. **Testing & Results** - Test cases and observations
6. **Conclusion** - Learning outcomes
7. **Source Code** - Full project code

## 📞 Support

For questions or improvements:
- Review the inline code comments
- Check the About section in the program
- Analyze the fragmentation calculations
- Experiment with different allocation patterns

## 📜 License

Educational use - MemTrack Learning Project

---

**Happy Learning! 🎓**
