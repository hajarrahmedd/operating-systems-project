package os_project.memory;

import java.util.concurrent.ConcurrentHashMap;

public class Memory {

    private final ConcurrentHashMap<String, Integer> memory;

    public Memory() {
        memory = new ConcurrentHashMap<>();
    }


    public void store(String variable, int value) {
        memory.put(variable, value);
        System.out.printf("Memory Update | %-8s = %-5d%n", variable, value);
    }


    public int load(String variable) {
        return memory.getOrDefault(variable, 0);
    }


    public void displayMemory() {
        System.out.println("\nFinal Memory State:");
        System.out.println("Variable | Value");
        System.out.println("----------------");
        memory.forEach((key, value) -> System.out.printf("%-8s | %-5d%n", key, value));
    }
}
