package com.memtrack;

import java.util.*;

/**
 * MemoryVisualizer provides visual representation and analysis of memory
 */
public class MemoryVisualizer {
    
    /**
     * Display memory map in a formatted table
     * @param manager MemoryManager instance
     */
    public static void displayMemoryMap(MemoryManager manager) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                      MEMORY MAP                                 ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-64s ║%n", "Start   End     Size    Status      PID");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        
        for (Block block : manager.getBlocks()) {
            String status = block.isAllocated() ? "Allocated" : "Free";
            String pid = block.isAllocated() ? "P" + block.getProcessId() : "---";
            String info = String.format("%-7d %-7d %-7d %-11s %s",
                    block.getStartAddress(),
                    block.getEndAddress(),
                    block.getSize(),
                    status,
                    pid);
            System.out.printf("║ %-64s ║%n", info);
        }
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }
    
    /**
     * Display memory visualization using bars
     * @param manager MemoryManager instance
     */
    public static void displayVisualMemory(MemoryManager manager) {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║            VISUAL MEMORY REPRESENTATION                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        List<Block> blocks = manager.getBlocks();
        int totalMemory = 0;
        for (Block block : blocks) {
            totalMemory += block.getSize();
        }
        
        // Display visual bar (50 characters width)
        System.out.print("Memory: |");
        for (Block block : blocks) {
            int barLength = (block.getSize() * 50) / totalMemory;
            if (barLength < 1 && block.getSize() > 0) barLength = 1;
            
            char symbol = block.isAllocated() ? '█' : '░';
            for (int i = 0; i < barLength; i++) {
                System.out.print(symbol);
            }
        }
        System.out.println("|");
        
        // Display legend
        System.out.println("\nLegend: █ = Allocated  |  ░ = Free");
    }
    
    /**
     * Display fragmentation analysis
     * @param manager MemoryManager instance
     */
    public static void displayFragmentationAnalysis(MemoryManager manager) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║            FRAGMENTATION ANALYSIS                              ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        
        int totalFree = manager.getTotalFreeMemory();
        int largestFree = manager.getLargestFreeBlock();
        int externalFrag = manager.getExternalFragmentation();
        int internalFrag = manager.getInternalFragmentation();
        
        System.out.printf("║ Total Free Memory:         %d units%-37s ║%n", totalFree, "");
        System.out.printf("║ Largest Free Block:        %d units%-37s ║%n", largestFree, "");
        System.out.printf("║ External Fragmentation:    %d units%-37s ║%n", externalFrag, "");
        System.out.printf("║ Internal Fragmentation:    %d units%-37s ║%n", internalFrag, "");
        
        if (totalFree > 0) {
            double externalFragPercent = ((double) externalFrag / totalFree) * 100;
            System.out.printf("║ External Frag Ratio:       %.2f%%%-45s ║%n", externalFragPercent, "");
        }
        
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }
    
    /**
     * Display memory statistics
     * @param manager MemoryManager instance
     */
    public static void displayMemoryStatistics(MemoryManager manager) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║               MEMORY STATISTICS                                ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        
        int totalAllocated = manager.getTotalAllocatedMemory();
        int totalFree = manager.getTotalFreeMemory();
        double utilization = manager.getMemoryUtilization();
        
        System.out.printf("║ Total Allocated Memory:    %d units%-37s ║%n", totalAllocated, "");
        System.out.printf("║ Total Free Memory:         %d units%-37s ║%n", totalFree, "");
        System.out.printf("║ Memory Utilization:        %.2f%%%-45s ║%n", utilization, "");
        System.out.printf("║ Number of Blocks:          %d%-51s ║%n", manager.getBlocks().size(), "");
        
        // Count free and allocated blocks
        int freeBlocks = 0;
        int allocatedBlocks = 0;
        for (Block block : manager.getBlocks()) {
            if (block.isAllocated()) allocatedBlocks++;
            else freeBlocks++;
        }
        
        System.out.printf("║ Allocated Blocks:          %d%-51s ║%n", allocatedBlocks, "");
        System.out.printf("║ Free Blocks:               %d%-51s ║%n", freeBlocks, "");
        
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }
    
    /**
     * Display list of all allocated processes
     * @param manager MemoryManager instance
     */
    public static void displayAllocatedProcesses(MemoryManager manager) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              ALLOCATED PROCESSES                               ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        
        boolean hasProcesses = false;
        for (Block block : manager.getBlocks()) {
            if (block.isAllocated()) {
                System.out.printf("║ Process ID: P%-5d | Start: %-6d | Size: %-6d | End: %-7d ║%n",
                        block.getProcessId(),
                        block.getStartAddress(),
                        block.getSize(),
                        block.getEndAddress());
                hasProcesses = true;
            }
        }
        
        if (!hasProcesses) {
            System.out.println("║                      No processes allocated                      ║");
        }
        
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }
    
    /**
     * Display comprehensive memory summary
     * @param manager MemoryManager instance
     */
    public static void displayComprehensiveSummary(MemoryManager manager) {
        displayMemoryStatistics(manager);
        displayVisualMemory(manager);
        displayFragmentationAnalysis(manager);
        displayMemoryMap(manager);
        displayAllocatedProcesses(manager);
    }
}
