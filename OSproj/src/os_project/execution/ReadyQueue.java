package os_project.execution;

import os_project.process.Process;
import java.util.LinkedList;
import java.util.Queue;

public class ReadyQueue {
    private final Queue<Process> queue;

    public ReadyQueue() {
        this.queue = new LinkedList<>();
    }

    public void enqueue(Process process) {
        queue.add(process);
        displayQueue();
    }

    public Process dequeue() {
        Process process = queue.poll();
        displayQueue();
        return process;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        System.out.print("Ready Queue: ");
        if (queue.isEmpty()) {
            System.out.println("Empty");
        } else {
            queue.forEach(p -> System.out.print("P" + p.getProcessId() + " "));
            System.out.println();
        }
    }
}
