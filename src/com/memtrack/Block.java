package com.memtrack;

/**
 * Block represents a memory block in the memory management system
 * Each block can be either allocated to a process or free
 */
public class Block {
    private int startAddress;      // Starting address of the memory block
    private int size;              // Size of the memory block
    private boolean allocated;     // true if allocated, false if free
    private int processId;         // Process ID if allocated, -1 if free
    
    /**
     * Constructor to create a Block
     * @param startAddress Starting address of the block
     * @param size Size of the block
     * @param allocated Status of the block
     * @param processId Process ID (use -1 for free blocks)
     */
    public Block(int startAddress, int size, boolean allocated, int processId) {
        this.startAddress = startAddress;
        this.size = size;
        this.allocated = allocated;
        this.processId = processId;
    }
    
    // Getters
    public int getStartAddress() {
        return startAddress;
    }
    
    public int getSize() {
        return size;
    }
    
    public boolean isAllocated() {
        return allocated;
    }
    
    public int getProcessId() {
        return processId;
    }
    
    public int getEndAddress() {
        return startAddress + size - 1;
    }
    
    // Setters
    public void setSize(int size) {
        this.size = size;
    }
    
    public void setAllocated(boolean allocated) {
        this.allocated = allocated;
    }
    
    public void setProcessId(int processId) {
        this.processId = processId;
    }
    
    @Override
    public String toString() {
        return String.format("[%d-%d] Size: %d | Status: %s | PID: %s",
                startAddress, getEndAddress(), size,
                allocated ? "Allocated" : "Free",
                allocated ? "P" + processId : "---");
    }
}
