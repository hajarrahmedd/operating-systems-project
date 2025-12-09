package os_project.execution;

import os_project.memory.Memory;
import os_project.process.Process;

public class Core extends Thread {
    private final int coreId;
    private final Memory sharedMemory;
    private final int timeQuantum;
    private Process currentTask;

    public Core(int coreId, Memory memory, int timeQuantum) {
        this.coreId = coreId;
        this.sharedMemory = memory;
        this.timeQuantum = timeQuantum;
        this.currentTask = null; 
    }

    public int getCoreId() {
        return coreId;
    }

    public synchronized void assignTask(Process task) {
        this.currentTask = task;
        System.out.printf("Core %d | Assigned: Process %d%n", coreId, task.getProcessId());
        notify();
    }

    public synchronized boolean isIdle() {
        return currentTask == null;
    }

    public synchronized Process getCurrentTask() {
        return currentTask;
    }

    @Override
    public void run() {
        try {
            while (true) {
                synchronized (this) {
                    while (currentTask == null) {
                        System.out.printf("Core %d | Status: Idle%n", coreId);
                        wait();
                    }
                }

                System.out.printf("Core %d | Processing: Process %d%n", coreId, currentTask.getProcessId());
                currentTask.execute(sharedMemory, timeQuantum);
                System.out.printf("Core %d | Completed: Process %d%n", coreId, currentTask.getProcessId());

                synchronized (this) {
                    currentTask = null;
                }
            }
        } catch (InterruptedException e) {
            System.out.printf("Core %d | Status: Shutting Down%n", coreId);
        }
    }
}
