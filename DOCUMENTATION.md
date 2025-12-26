# 📖 MemTrack - Complete Project Documentation

## Table of Contents
1. [Project Overview](#project-overview)
2. [Algorithm Explanation](#algorithm-explanation)
3. [Code Walkthrough](#code-walkthrough)
4. [Example Scenarios](#example-scenarios)
5. [Fragmentation Analysis](#fragmentation-analysis)
6. [Testing Guide](#testing-guide)

---

## Project Overview

**MemTrack** is a Java-based Memory Management Simulator that demonstrates how operating systems allocate and manage memory for processes.

### Real-World Applications
- Operating System Design
- Memory Management in Kernels
- Virtual Memory Systems
- Embedded Systems Memory Management

---

## Algorithm Explanation

### Understanding Memory Allocation

Memory is divided into **blocks** (both free and allocated).

```
Total Memory: 1000 units

Initial State:
[0-999] Free (1000 units)

After allocation:
[0-399]   Allocated (P1, 400 units)
[400-699] Free (300 units)
[700-999] Allocated (P2, 300 units)
```

### Algorithm 1: First Fit

**How it works:**
1. Search memory blocks from start to end
2. Find FIRST block that is free AND large enough
3. Allocate the process there
4. If leftover space, create new free block

**Advantages:**
- ⚡ Fast (O(n) time complexity)
- 💾 Low overhead

**Disadvantages:**
- 💔 Creates more fragmentation over time
- ❌ Leaves small unusable fragments

**Example:**
```
Memory: [Free 500] [Alloc 200] [Free 300]

Allocate 450 units with First Fit:
↓ Finds first free block of size 500 ✓
Allocation: [Alloc 450] [Free 50] [Alloc 200] [Free 300]
```

### Algorithm 2: Best Fit

**How it works:**
1. Search ALL free blocks
2. Find SMALLEST block that fits
3. Allocate to that block
4. Creates minimal leftover space

**Advantages:**
- 🎯 Best memory utilization
- 💯 Minimizes wasted space

**Disadvantages:**
- 🐌 Slower (searches all blocks)
- 💔 Can create tiny unusable fragments

**Example:**
```
Memory: [Free 500] [Alloc 200] [Free 300]

Allocate 250 units with Best Fit:
↓ Compares free blocks: 500, 300
↓ Chooses 300 (smallest that fits) ✓
Allocation: [Free 500] [Alloc 200] [Alloc 250] [Free 50]
```

### Algorithm 3: Worst Fit

**How it works:**
1. Search ALL free blocks
2. Find LARGEST free block
3. Allocate to that block
4. Aims to prevent small fragments

**Advantages:**
- 🎲 Balanced approach
- 🧩 Might better prevent tiny fragments

**Disadvantages:**
- 🐌 Slower than First Fit
- 💔 Still creates fragmentation

**Example:**
```
Memory: [Free 500] [Alloc 200] [Free 300]

Allocate 250 units with Worst Fit:
↓ Finds largest free block: 500 ✓
Allocation: [Alloc 250] [Free 250] [Alloc 200] [Free 300]
```

---

## Code Walkthrough

### 1. Block Class

```java
public class Block {
    private int startAddress;      // Where block starts
    private int size;              // How big it is
    private boolean allocated;     // Used or free?
    private int processId;         // Which process (if allocated)
}
```

**Key Methods:**
- `getStartAddress()` - Get block's starting position
- `getSize()` - Get block's size
- `isAllocated()` - Check if block is in use
- `getProcessId()` - Get process ID

### 2. MemoryManager Class

#### Allocation Methods

```java
// First Fit Algorithm
public int allocateFirstFit(int processSize) {
    // Loop through blocks
    for (Block block : blocks) {
        // Check if free AND big enough
        if (!block.isAllocated() && block.getSize() >= processSize) {
            // Allocate and return Process ID
            return allocateBlock(blockIndex, processSize);
        }
    }
    return -1; // Failed
}

// Best Fit Algorithm
public int allocateBestFit(int processSize) {
    int bestIndex = -1;
    int bestSize = Integer.MAX_VALUE;
    
    // Find smallest free block that fits
    for (Block block : blocks) {
        if (!block.isAllocated() && block.getSize() >= processSize) {
            if (block.getSize() < bestSize) {
                bestIndex = i;
                bestSize = block.getSize();
            }
        }
    }
    
    if (bestIndex != -1) {
        return allocateBlock(bestIndex, processSize);
    }
    return -1;
}

// Worst Fit Algorithm
public int allocateWorstFit(int processSize) {
    int worstIndex = -1;
    int worstSize = -1;
    
    // Find largest free block
    for (Block block : blocks) {
        if (!block.isAllocated() && block.getSize() >= processSize) {
            if (block.getSize() > worstSize) {
                worstIndex = i;
                worstSize = block.getSize();
            }
        }
    }
    
    if (worstIndex != -1) {
        return allocateBlock(worstIndex, processSize);
    }
    return -1;
}
```

#### Helper Method: Block Allocation

```java
private int allocateBlock(int blockIndex, int processSize) {
    Block block = blocks.get(blockIndex);
    int remaining = block.getSize() - processSize;
    
    // Mark as allocated
    block.setSize(processSize);
    block.setAllocated(true);
    block.setProcessId(nextProcessId);
    
    // Create free block if space remains
    if (remaining > 0) {
        Block freeBlock = new Block(
            block.getStartAddress() + processSize,
            remaining,
            false,
            -1
        );
        blocks.add(blockIndex + 1, freeBlock);
    }
    
    return nextProcessId++;
}
```

#### Deallocation

```java
public void deallocate(int processId) {
    // Find block with this process ID
    for (Block block : blocks) {
        if (block.isAllocated() && block.getProcessId() == processId) {
            block.setAllocated(false);  // Mark as free
            block.setProcessId(-1);
            mergeFreeBlocks();          // Merge adjacent free blocks
            return;
        }
    }
}
```

#### Block Merging (Important!)

```java
private void mergeFreeBlocks() {
    for (int i = 0; i < blocks.size() - 1; i++) {
        Block current = blocks.get(i);
        Block next = blocks.get(i + 1);
        
        // If both free, merge them
        if (!current.isAllocated() && !next.isAllocated()) {
            current.setSize(current.getSize() + next.getSize());
            blocks.remove(i + 1);
            i--;  // Check again for more merges
        }
    }
}
```

#### Fragmentation Calculations

```java
// External Fragmentation = Total Free - Largest Free Block
public int getExternalFragmentation() {
    int totalFree = 0;
    int largestFree = 0;
    
    for (Block block : blocks) {
        if (!block.isAllocated()) {
            totalFree += block.getSize();
            largestFree = Math.max(largestFree, block.getSize());
        }
    }
    
    return totalFree - largestFree;
}

// Memory Utilization = (Allocated / Total) * 100
public double getMemoryUtilization() {
    return (double) getTotalAllocatedMemory() / totalMemory * 100;
}
```

---

## Example Scenarios

### Scenario 1: First Fit with Fragmentation

```
Initial Memory: 1000 units (all free)

Step 1: Allocate 250 units (P1)
Memory: [P1: 250] [Free: 750]

Step 2: Allocate 300 units (P2)
Memory: [P1: 250] [P2: 300] [Free: 450]

Step 3: Allocate 200 units (P3)
Memory: [P1: 250] [P2: 300] [P3: 200] [Free: 250]

Step 4: Deallocate P2 (middle)
Memory: [P1: 250] [Free: 300] [P3: 200] [Free: 250]

Step 5: Merge Free Blocks
Memory: [P1: 250] [Free: 550] [P3: 200]

Fragmentation Analysis:
- Total Free: 550 units
- Largest Contiguous: 550 units
- External Fragmentation: 550 - 550 = 0 units
```

### Scenario 2: Best Fit vs Worst Fit

```
Memory: [Free: 200] [Alloc: 300] [Free: 150] [Alloc: 100] [Free: 250]

Try to allocate 100 units:

BEST FIT:
Candidates: 200, 150, 250
Chooses: 150 (smallest that fits)
Result: Wastes 50 units in that block

WORST FIT:
Candidates: 200, 150, 250
Chooses: 250 (largest)
Result: Leaves 150 units free (better for future)
```

### Scenario 3: Fragmentation Growth

```
Total Memory: 1000 units

Operations:
- Alloc 100 (P1): [100A] [900F]
- Alloc 100 (P2): [100A] [100A] [800F]
- Alloc 100 (P3): [100A] [100A] [100A] [700F]
- Alloc 100 (P4): [100A] [100A] [100A] [100A] [600F]
- Dealloc P2:     [100A] [100F] [100A] [100A] [600F]
- Alloc 250:      [100A] [100F] [100A] [100A] [250A] [350F]
- Dealloc P1:     [100F] [100F] [100A] [100A] [250A] [350F]
- Merge:          [200F] [100A] [100A] [250A] [350F]

External Fragmentation: (200 + 350) - 350 = 200 units
Wasted space that can't be used!
```

---

## Fragmentation Analysis

### What is Fragmentation?

**External Fragmentation**
- Total free memory exists
- BUT no contiguous block is large enough
- Caused by: Allocation + Deallocation pattern

**Internal Fragmentation**
- Allocated block larger than process needs
- Wasted space WITHIN allocated block
- (Minimized in our implementation)

### Why Does It Happen?

```
Pattern causing fragmentation:

1. Alloc 50, 50, 50, 50, 50 (5 processes × 50 units)
   Memory: [50A] [50A] [50A] [50A] [50A]

2. Dealloc 2nd and 4th
   Memory: [50A] [50F] [50A] [50F] [50A]

3. Try to alloc 120 units
   Total free: 100 units ✗
   Largest block: 50 units ✗
   Result: FAILURE (even though 100 free!)
```

### Measuring Fragmentation

```
Total Free Memory: 500 units
Largest Free Block: 300 units
External Fragmentation: 500 - 300 = 200 units

Fragmentation Ratio: 200/500 = 40%
(40% of free memory is fragmented)
```

---

## Testing Guide

### Test Case 1: Basic Allocation and Deallocation

```
1. Initialize with 1000 units
2. Allocate 300 (P1) using First Fit
3. Allocate 200 (P2) using First Fit
4. View Memory Map
5. Deallocate P1
6. View Fragmentation
7. Allocate 400 (P3) using Best Fit
8. View Complete Summary
```

### Test Case 2: Fragmentation Comparison

```
Setup: Total = 1000
1. Allocate 100 × 5 processes
2. Deallocate every other process
3. Compare algorithms:
   - First Fit: allocate 250
   - Best Fit: allocate 250
   - Worst Fit: allocate 250
4. Observe which creates best utilization
```

### Test Case 3: Extreme Fragmentation

```
1. Initialize with 500 units
2. Allocate: 50, 50, 50, 50, 50, 50, 50, 50, 50, 50
3. Deallocate: P2, P4, P6, P8, P10
4. View fragmentation
5. Try to allocate 120 units
6. Observe failure despite 250 free units
```

### Test Case 4: Block Merging

```
1. Allocate: 200, 300, 200 (P1, P2, P3)
2. View memory map
3. Deallocate P2 (middle)
4. Check if blocks merged automatically
5. Deallocate P1
6. View merged result
```

---

## Key Takeaways

### Algorithm Performance

| Algorithm | Speed | Utilization | Fragmentation |
|-----------|-------|-------------|---------------|
| First Fit | 🟢 Fast | 🟡 Medium | 🔴 High |
| Best Fit | 🔴 Slow | 🟢 High | 🟡 Medium |
| Worst Fit | 🟡 Medium | 🟡 Medium | 🟡 Medium |

### When to Use Each

- **First Fit**: When speed matters, can tolerate some fragmentation
- **Best Fit**: When memory is limited, need best utilization
- **Worst Fit**: When balanced approach preferred

### Important Concepts

✅ **Block Merging** - Critical for reducing fragmentation
✅ **Contiguous Allocation** - Requires continuous memory
✅ **Fragmentation** - Inevitable in dynamic memory systems
✅ **Algorithm Choice** - Affects system performance

---

**Created for educational purposes - Study and Learn! 🎓**
