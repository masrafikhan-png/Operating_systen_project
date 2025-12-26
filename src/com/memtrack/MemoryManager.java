package com.memtrack;

import java.util.*;

/**
 * MemoryManager handles memory allocation and deallocation
 * Implements First Fit, Best Fit, and Worst Fit allocation strategies
 */
public class MemoryManager {
    private List<Block> blocks;
    private int totalMemory;
    private int nextProcessId;
    
    /**
     * Constructor initializes memory with a given total size
     * @param totalMemory Total memory size in units
     */
    public MemoryManager(int totalMemory) {
        this.totalMemory = totalMemory;
        this.blocks = new ArrayList<>();
        this.nextProcessId = 1;
        
        // Initially, all memory is free
        blocks.add(new Block(0, totalMemory, false, -1));
    }
    
    /**
     * First Fit Algorithm: Allocate the first free block that is large enough
     * @param processSize Size of process to allocate
     * @return Process ID if successful, -1 if failed
     */
    public int allocateFirstFit(int processSize) {
        for (int i = 0; i < blocks.size(); i++) {
            Block block = blocks.get(i);
            
            // Check if block is free and large enough
            if (!block.isAllocated() && block.getSize() >= processSize) {
                return allocateBlock(i, processSize);
            }
        }
        System.out.println("❌ Memory allocation failed: Not enough contiguous memory!");
        return -1;
    }
    
    /**
     * Best Fit Algorithm: Allocate the smallest free block that fits the process
     * @param processSize Size of process to allocate
     * @return Process ID if successful, -1 if failed
     */
    public int allocateBestFit(int processSize) {
        int bestIndex = -1;
        int bestSize = Integer.MAX_VALUE;
        
        for (int i = 0; i < blocks.size(); i++) {
            Block block = blocks.get(i);
            
            // Find the smallest free block that fits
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
        
        System.out.println("❌ Memory allocation failed: Not enough contiguous memory!");
        return -1;
    }
    
    /**
     * Worst Fit Algorithm: Allocate the largest free block
     * @param processSize Size of process to allocate
     * @return Process ID if successful, -1 if failed
     */
    public int allocateWorstFit(int processSize) {
        int worstIndex = -1;
        int worstSize = -1;
        
        for (int i = 0; i < blocks.size(); i++) {
            Block block = blocks.get(i);
            
            // Find the largest free block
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
        
        System.out.println("❌ Memory allocation failed: Not enough contiguous memory!");
        return -1;
    }
    
    /**
     * Helper method to allocate a block at given index
     * Splits block if there's remaining space
     * @param blockIndex Index of the block to allocate
     * @param processSize Size of process
     * @return Process ID assigned to the process
     */
    private int allocateBlock(int blockIndex, int processSize) {
        Block block = blocks.get(blockIndex);
        int remaining = block.getSize() - processSize;
        
        // Allocate the block to the process
        block.setSize(processSize);
        block.setAllocated(true);
        block.setProcessId(nextProcessId);
        
        // If there's remaining space, create a new free block
        if (remaining > 0) {
            Block freeBlock = new Block(
                    block.getStartAddress() + processSize,
                    remaining,
                    false,
                    -1
            );
            blocks.add(blockIndex + 1, freeBlock);
        }
        
        int pid = nextProcessId;
        nextProcessId++;
        System.out.println("✅ Process P" + pid + " allocated successfully!");
        return pid;
    }
    
    /**
     * Deallocate a process and free its memory
     * @param processId Process ID to deallocate
     */
    public void deallocate(int processId) {
        for (Block block : blocks) {
            if (block.isAllocated() && block.getProcessId() == processId) {
                block.setAllocated(false);
                block.setProcessId(-1);
                mergeFreeBlocks();
                System.out.println("✅ Process P" + processId + " deallocated successfully!");
                return;
            }
        }
        System.out.println("❌ Process P" + processId + " not found!");
    }
    
    /**
     * Merge adjacent free blocks to reduce external fragmentation
     */
    private void mergeFreeBlocks() {
        for (int i = 0; i < blocks.size() - 1; i++) {
            Block current = blocks.get(i);
            Block next = blocks.get(i + 1);
            
            // If both blocks are free, merge them
            if (!current.isAllocated() && !next.isAllocated()) {
                current.setSize(current.getSize() + next.getSize());
                blocks.remove(i + 1);
                i--;  // Check again in case there are more adjacent free blocks
            }
        }
    }
    
    /**
     * Calculate internal fragmentation
     * This occurs when allocated block is larger than the process size
     * For this implementation, we track it per allocation decision
     * @return Total internal fragmentation in memory
     */
    public int getInternalFragmentation() {
        // In this implementation, internal fragmentation is 0
        // because we split blocks exactly to process size
        return 0;
    }
    
    /**
     * Calculate external fragmentation
     * Total free memory - Largest contiguous free block
     * @return External fragmentation value
     */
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
    
    /**
     * Get total free memory
     * @return Total free memory size
     */
    public int getTotalFreeMemory() {
        int totalFree = 0;
        for (Block block : blocks) {
            if (!block.isAllocated()) {
                totalFree += block.getSize();
            }
        }
        return totalFree;
    }
    
    /**
     * Get total allocated memory
     * @return Total allocated memory size
     */
    public int getTotalAllocatedMemory() {
        return totalMemory - getTotalFreeMemory();
    }
    
    /**
     * Get the largest contiguous free block
     * @return Size of largest free block
     */
    public int getLargestFreeBlock() {
        int largest = 0;
        for (Block block : blocks) {
            if (!block.isAllocated()) {
                largest = Math.max(largest, block.getSize());
            }
        }
        return largest;
    }
    
    /**
     * Get list of all blocks
     * @return List of memory blocks
     */
    public List<Block> getBlocks() {
        return new ArrayList<>(blocks);
    }
    
    /**
     * Get memory utilization percentage
     * @return Utilization percentage (0-100)
     */
    public double getMemoryUtilization() {
        return (double) getTotalAllocatedMemory() / totalMemory * 100;
    }
    
    /**
     * Check if a process exists
     * @param processId Process ID to check
     * @return true if process exists
     */
    public boolean processExists(int processId) {
        for (Block block : blocks) {
            if (block.isAllocated() && block.getProcessId() == processId) {
                return true;
            }
        }
        return false;
    }
}
