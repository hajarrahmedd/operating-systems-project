package os_project;

import os_project.utils.*;
import os_project.memory.Memory;
import os_project.process.Process;
import os_project.execution.ReadyQueue;
import os_project.scheduler.Scheduler;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try {
             Scanner scanner = new Scanner(System.in);

             System.out.print("Enter value for a: ");
            int a = scanner.nextInt();

            System.out.print("Enter value for b: ");
            int b = scanner.nextInt();

            System.out.print("Enter value for c: ");
            int c = scanner.nextInt();

             scanner.close();

             Memory memory = new Memory();
            memory.store("a", a);  
            memory.store("b", b);  
            memory.store("c", c); 


            List<String> rawInstructions1 = Parser.readFile("input/program_1.txt", a, b, c);
            List<Instruction> instructions1 = Parser.parseInstructions(rawInstructions1);
            Process process1 = new Process(1, instructions1);

            List<String> rawInstructions2 = Parser.readFile("input/program_2.txt", a, b, c);
            List<Instruction> instructions2 = Parser.parseInstructions(rawInstructions2);
            Process process2 = new Process(2, instructions2);

            List<String> rawInstructions3 = Parser.readFile("input/program_3.txt", a, b, c);
            List<Instruction> instructions3 = Parser.parseInstructions(rawInstructions3);
            Process process3 = new Process(3, instructions3);


            ReadyQueue readyQueue = new ReadyQueue();
            readyQueue.enqueue(process1);
            readyQueue.enqueue(process2);
            readyQueue.enqueue(process3);


            int numberOfCores = 2; 
            int timeQuantum = 2;  

            Scheduler scheduler = new Scheduler(readyQueue, memory, numberOfCores, timeQuantum);

            scheduler.startScheduling();

            System.out.println("\nFinal Memory State:");
            memory.displayMemory();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
