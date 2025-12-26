package com.memtrack;

import java.util.*;

/**
 * Main class provides the interactive menu-driven interface
 * for the Memory Management Simulator
 */
public class Main {
    private static MemoryManager memoryManager;
    private static Scanner scanner;
    private static int currentAllocationStrategy = 1; // 1=FirstFit, 2=BestFit, 3=WorstFit
    
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        
        // Welcome banner
        displayWelcomeBanner();
        
        // Initialize memory
        int totalMemory = getMemorySize();
        memoryManager = new MemoryManager(totalMemory);
        
        // Main menu loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    allocateMemory();
                    break;
                case 2:
                    deallocateMemory();
                    break;
                case 3:
                    selectAllocationStrategy();
                    break;
                case 4:
                    MemoryVisualizer.displayMemoryMap(memoryManager);
                    break;
                case 5:
                    MemoryVisualizer.displayVisualMemory(memoryManager);
                    break;
                case 6:
                    MemoryVisualizer.displayFragmentationAnalysis(memoryManager);
                    break;
                case 7:
                    MemoryVisualizer.displayMemoryStatistics(memoryManager);
                    break;
                case 8:
                    MemoryVisualizer.displayComprehensiveSummary(memoryManager);
                    break;
                case 9:
                    displayAbout();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n✅ Thank you for using Memory Management Simulator!");
                    System.out.println("Goodbye! 👋\n");
                    break;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Display welcome banner
     */
    private static void displayWelcomeBanner() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                ║");
        System.out.println("║        🧠 MEMORY MANAGEMENT SIMULATOR WITH FRAGMENTATION 🧠    ║");
        System.out.println("║                                                                ║");
        System.out.println("║              Intermediate OS Project - MemTrack                ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }
    
    /**
     * Get total memory size from user
     * @return Total memory size
     */
    private static int getMemorySize() {
        System.out.println("\n📋 System Initialization");
        System.out.println("═══════════════════════════════════════════════════════════════");
        int size = getIntInput("Enter total memory size (units): ");
        
        if (size <= 0) {
            System.out.println("⚠️  Invalid size! Setting default memory to 1000 units.");
            size = 1000;
        }
        
        System.out.println("✅ Memory initialized with " + size + " units\n");
        return size;
    }
    
    /**
     * Display main menu
     */
    private static void displayMainMenu() {
        String strategy = getStrategyName(currentAllocationStrategy);
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                      MAIN MENU                                 ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                ║");
        System.out.println("║  1. Allocate Memory (using " + String.format("%-35s", strategy + ")") + " ║");
        System.out.println("║  2. Deallocate Memory                                          ║");
        System.out.println("║  3. Change Allocation Strategy                                ║");
        System.out.println("║  4. View Memory Map                                            ║");
        System.out.println("║  5. View Visual Memory                                         ║");
        System.out.println("║  6. View Fragmentation Analysis                               ║");
        System.out.println("║  7. View Memory Statistics                                     ║");
        System.out.println("║  8. View Complete Summary                                      ║");
        System.out.println("║  9. About Project                                              ║");
        System.out.println("║  0. Exit                                                       ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }
    
    /**
     * Get strategy name from strategy code
     * @param strategy Strategy code
     * @return Strategy name
     */
    private static String getStrategyName(int strategy) {
        switch (strategy) {
            case 1: return "First Fit";
            case 2: return "Best Fit";
            case 3: return "Worst Fit";
            default: return "Unknown";
        }
    }
    
    /**
     * Allocate memory for a process
     */
    private static void allocateMemory() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    ALLOCATE MEMORY                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        int processSize = getIntInput("Enter process size (units): ");
        
        if (processSize <= 0) {
            System.out.println("❌ Invalid process size!");
            return;
        }
        
        int processId;
        switch (currentAllocationStrategy) {
            case 1:
                System.out.println("\n🔍 Using First Fit Algorithm...");
                processId = memoryManager.allocateFirstFit(processSize);
                break;
            case 2:
                System.out.println("\n🔍 Using Best Fit Algorithm...");
                processId = memoryManager.allocateBestFit(processSize);
                break;
            case 3:
                System.out.println("\n🔍 Using Worst Fit Algorithm...");
                processId = memoryManager.allocateWorstFit(processSize);
                break;
            default:
                processId = -1;
        }
        
        if (processId != -1) {
            System.out.println("📊 Allocation Details:");
            System.out.println("   Process ID: P" + processId);
            System.out.println("   Size: " + processSize + " units");
            System.out.println("   Strategy: " + getStrategyName(currentAllocationStrategy));
        }
    }
    
    /**
     * Deallocate memory for a process
     */
    private static void deallocateMemory() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                  DEALLOCATE MEMORY                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        // Display allocated processes
        System.out.println("\n📋 Allocated Processes:");
        boolean hasProcesses = false;
        for (Block block : memoryManager.getBlocks()) {
            if (block.isAllocated()) {
                System.out.println("   P" + block.getProcessId() + " (Size: " + block.getSize() + " units)");
                hasProcesses = true;
            }
        }
        
        if (!hasProcesses) {
            System.out.println("   No processes allocated!");
            return;
        }
        
        int processId = getIntInput("\nEnter Process ID to deallocate (enter number only): ");
        memoryManager.deallocate(processId);
    }
    
    /**
     * Allow user to select allocation strategy
     */
    private static void selectAllocationStrategy() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║            SELECT ALLOCATION STRATEGY                          ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. First Fit      - Allocate first block large enough         ║");
        System.out.println("║  2. Best Fit       - Allocate smallest block that fits         ║");
        System.out.println("║  3. Worst Fit      - Allocate largest available block          ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
        
        int choice = getIntInput("Enter your choice: ");
        
        if (choice >= 1 && choice <= 3) {
            currentAllocationStrategy = choice;
            System.out.println("✅ Allocation strategy changed to: " + getStrategyName(choice));
        } else {
            System.out.println("❌ Invalid choice!");
        }
    }
    
    /**
     * Display project information
     */
    private static void displayAbout() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    PROJECT INFORMATION                         ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                ║");
        System.out.println("║ Project: Memory Management Simulator with Fragmentation        ║");
        System.out.println("║ Type: Intermediate-Level OS Project                           ║");
        System.out.println("║ Language: Java                                                ║");
        System.out.println("║                                                                ║");
        System.out.println("║ 📚 Features:                                                   ║");
        System.out.println("║    • First Fit Allocation Algorithm                            ║");
        System.out.println("║    • Best Fit Allocation Algorithm                             ║");
        System.out.println("║    • Worst Fit Allocation Algorithm                            ║");
        System.out.println("║    • Memory Deallocation & Block Merging                       ║");
        System.out.println("║    • Internal & External Fragmentation Calculation             ║");
        System.out.println("║    • Visual Memory Map Display                                 ║");
        System.out.println("║    • Real-time Memory Statistics                               ║");
        System.out.println("║                                                                ║");
        System.out.println("║ 🎯 Concepts Covered:                                           ║");
        System.out.println("║    • Dynamic Memory Allocation                                 ║");
        System.out.println("║    • Memory Fragmentation                                      ║");
        System.out.println("║    • Contiguous Memory Allocation                              ║");
        System.out.println("║    • Block Management & Merging                                ║");
        System.out.println("║                                                                ║");
        System.out.println("║ 💡 Perfect for: OS Curriculum, System Programming Study       ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }
    
    /**
     * Get integer input from user with error handling
     * @param prompt Prompt message
     * @return Integer input
     */
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input! Please enter a valid number.");
            return -1;
        }
    }
}
