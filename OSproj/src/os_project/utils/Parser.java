package os_project.utils;

import java.io.*;
import java.util.*;

public class Parser {

    public static List<String> readFile(String filename, int a, int b, int c) throws IOException {
        List<String> instructions = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = reader.readLine()) != null) {
            line = replaceInputWithValues(line, a, b, c);
            instructions.add(line.trim());
        }
        reader.close();
        return instructions;
    }

    private static String replaceInputWithValues(String line, int a, int b, int c) {
        if (line.contains("assign")) {

            line = line.replace("a input", "a " + a)
                       .replace("b input", "b " + b)
                       .replace("c input", "c " + c);
        }
        return line;
    }

    public static List<Instruction> parseInstructions(List<String> rawInstructions) {
        List<Instruction> instructions = new ArrayList<>();

        for (String line : rawInstructions) {
            line = line.trim();
            if (line.isEmpty()) {

                continue;
            }

            String[] parts = line.split(" ");

            try {
                if (parts[0].equalsIgnoreCase("assign")) {
                    if (parts.length == 3) {
                        String variable = parts[1];
                        int value = Integer.parseInt(parts[2]);
                        instructions.add(new AssignmentInstruction(variable, value));
                    } else if (parts.length == 5) {
                        String variable = parts[1];
                        String operation = parts[2];
                        String operand1 = parts[3];
                        String operand2 = parts[4];
                        instructions.add(new ArithmeticInstruction(operation, operand1, operand2, variable));
                    }
                } else if (parts[0].equalsIgnoreCase("add") ||
                           parts[0].equalsIgnoreCase("subtract") ||
                           parts[0].equalsIgnoreCase("multiply") ||
                           parts[0].equalsIgnoreCase("divide")) {
                    String operation = parts[0];
                    String operand1 = parts[1];
                    String operand2 = parts[2];
                    instructions.add(new ArithmeticInstruction(operation, operand1, operand2, null));
                } else if (parts[0].equalsIgnoreCase("print")) {
                    String variable = parts[1];
                    instructions.add(new PrintInstruction(variable));
                } else {
                    System.err.println("Unsupported instruction: " + line);
                }
            } catch (Exception e) {
                System.err.println("Error parsing instruction: " + line);
                e.printStackTrace();
            }
        }
        return instructions;
    }
}
