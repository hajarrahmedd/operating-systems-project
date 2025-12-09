package os_project.scheduler;

import os_project.execution.Core;
import os_project.execution.ReadyQueue;
import os_project.memory.Memory;
import os_project.process.Process;

import java.util.ArrayList;
import java.util.List;

public class Scheduler {
    private final ReadyQueue readyQueue;
    private final List<Core> cores;
    private final int timeQuantum;

    public Scheduler(ReadyQueue readyQueue, Memory memory, int numberOfCores, int timeQuantum) {
        this.readyQueue = readyQueue;
        this.timeQuantum = timeQuantum;
        this.cores = new ArrayList<>();

        for (int i = 0; i < numberOfCores; i++) {
            cores.add(new Core(i, memory, timeQuantum));
        }
    }

    public void startScheduling() {
        int cycle = 0;

        for (Core core : cores) {
            core.start();
        }

        while (!readyQueue.isEmpty()) {
            System.out.printf("\n%-8s %-8s%n", "Cycle", cycle);
            System.out.println("----------------");
            for (Core core : cores) {
                if (readyQueue.isEmpty()) break;

                Process task = readyQueue.dequeue();
                core.assignTask(task);

                while (!core.isIdle()) {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                if (task != null && !task.isComplete()) {
                    readyQueue.enqueue(task);
                }
            }

            readyQueue.displayQueue();
            cycle++;
        }

        for (Core core : cores) {
            core.interrupt();
        }

        for (Core core : cores) {
            try {
                core.join();
                System.out.printf("Core %d | Status: Finished%n", core.getCoreId());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
