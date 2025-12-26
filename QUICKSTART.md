# 🚀 Quick Start Guide - MemTrack

## Step 1: Navigate to Project Directory
```bash
cd d:\MemTrack
```

## Step 2: Compile the Project
```bash
javac -d bin src\com\memtrack\*.java
```

## Step 3: Run the Program
```bash
java -cp bin com.memtrack.Main
```

OR simply double-click **run.bat**

---

## 📝 First Time Usage

### Quick Session Example

```
1. Enter memory size: 1000
2. Choose allocation strategy: 1 (First Fit)
3. Allocate memory:
   - Enter process size: 400
   - Allocate another: 300
   - Allocate another: 200
4. View Memory Map (Option 4)
5. View Fragmentation (Option 6)
6. Deallocate a process (Option 2)
7. View Complete Summary (Option 8)
```

---

## 🎯 What Each Menu Option Does

### 1️⃣ Allocate Memory
- Enter process size
- System allocates using selected strategy
- Shows if successful or failed

### 2️⃣ Deallocate Memory
- Shows all allocated processes
- Enter process ID to remove
- Memory is freed and blocks merge automatically

### 3️⃣ Change Allocation Strategy
- Switch between:
  - **First Fit** (Fast ⚡)
  - **Best Fit** (Efficient 📊)
  - **Worst Fit** (Balanced ⚖️)

### 4️⃣ View Memory Map
- Detailed table of all blocks
- Shows address range, size, and status

### 5️⃣ View Visual Memory
- ASCII bar chart visualization
- █ = Allocated | ░ = Free

### 6️⃣ View Fragmentation Analysis
- External fragmentation details
- Free memory breakdown
- Fragmentation statistics

### 7️⃣ View Memory Statistics
- Allocated/Free memory amounts
- Memory utilization percentage
- Number of blocks

### 8️⃣ View Complete Summary
- All above information in one view
- Comprehensive analysis

### 9️⃣ About Project
- Project information
- Features overview
- Concepts covered

### ⏹️ Exit (0)
- Close the program

---

## 💡 Learning Tips

### To Understand First Fit:
1. Allocate several processes
2. Deallocate middle process
3. Allocate new larger process
4. Observe if it goes to first available space

### To Understand Best Fit:
1. Switch to Best Fit strategy
2. Allocate same processes
3. Compare with First Fit results
4. Notice better memory utilization

### To Understand Worst Fit:
1. Switch to Worst Fit strategy
2. Repeat allocations
3. Compare fragmentation with other algorithms

### To See Fragmentation:
1. Allocate: 100, 100, 100, 100, 100
2. Deallocate: 2nd and 4th
3. Try to allocate 250
4. View fragmentation analysis
5. Notice failure despite 200 free memory

---

## 📊 Sample Output

When you view Memory Map:
```
═════════════════════════════════════════════════════════════
                    MEMORY MAP
─────────────────────────────────────────────────────────────
Start  End   Size   Status     PID
0      399   400    Allocated  P1
400    599   200    Free       ---
600    899   300    Allocated  P2
900    999   100    Free       ---
═════════════════════════════════════════════════════════════
```

When you view Visual Memory:
```
Memory: |████████░░░░░████████░░|
Legend: █ = Allocated  |  ░ = Free
```

When you view Fragmentation:
```
═════════════════════════════════════════════════════════════
         FRAGMENTATION ANALYSIS
─────────────────────────────────────────────────────────────
Total Free Memory:       300 units
Largest Free Block:      200 units
External Fragmentation:  100 units
External Frag Ratio:     33.33%
═════════════════════════════════════════════════════════════
```

---

## ⚡ Keyboard Shortcuts

- **Ctrl+C**: Exit program anytime
- **Enter**: Confirm input

---

## 🔧 Troubleshooting

### "Command not recognized"
- Make sure you're in `d:\MemTrack` directory
- Check Java is installed: `java -version`

### "Cannot find symbol"
- Recompile: `javac -d bin src\com\memtrack\*.java`
- Make sure all 4 Java files are in `src\com\memtrack\`

### "Invalid input"
- Enter only numbers when asked for size/ID
- No decimal points
- No special characters

### Program won't allocate
- Check if available free memory is large enough
- Use View Memory Map to see current state
- Try deallocating some processes first

---

## 📚 File Structure

```
d:\MemTrack\
├── src\
│   └── com\memtrack\
│       ├── Block.java           ← Memory block representation
│       ├── MemoryManager.java    ← Allocation algorithms
│       ├── MemoryVisualizer.java ← Display functions
│       └── Main.java             ← Menu interface
├── bin\                          ← Compiled files (auto-created)
├── README.md                     ← Full documentation
├── DOCUMENTATION.md              ← Detailed explanations
├── QUICKSTART.md                 ← This file
└── run.bat                       ← Easy run script
```

---

## 🎓 Learning Outcomes

After using MemTrack, you'll understand:
✅ How memory allocation works
✅ Differences between allocation algorithms
✅ What fragmentation is and why it matters
✅ How blocks are managed and merged
✅ Real operating system memory challenges

---

## 📞 Need Help?

1. Read DOCUMENTATION.md for detailed explanations
2. Check examples in README.md
3. Try the sample test cases above
4. Experiment with the simulator yourself!

---

**Happy Learning! 🎉**

Start with: `java -cp bin com.memtrack.Main`
