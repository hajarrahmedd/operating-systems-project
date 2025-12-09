package os_project.utils;

import os_project.memory.Memory;

public class ArithmeticInstruction extends Instruction {

    private final String operation;
    private final String operand1;
    private final String operand2;
    private final String resultVariable;

    public ArithmeticInstruction(String operation, String operand1, String operand2, String resultVariable) {
        this.operation = operation;
        this.operand1 = operand1;
        this.operand2 = operand2;
        this.resultVariable = resultVariable;
    }

    @Override
    public void execute(Memory memory) {
        int val1 = memory.load(operand1);  
        int val2 = memory.load(operand2); 
        int result;


        switch (operation.toLowerCase()) {
            case "add":
                result = val1 + val2;
                break;
            case "subtract":
                result = val1 - val2;
                break;
            case "multiply":
                result = val1 * val2;
                break;
            case "divide":
                if (val2 != 0) {
                    result = val1 / val2;
                } else {
                    System.out.println("Error: Division by zero.");
                    return;
                }
                break;
            default:
                System.out.println("Unsupported operation: " + operation);
                return;
        }


        if (resultVariable != null) {
            memory.store(resultVariable, result);
            System.out.printf("Arithmetic Operation | %s = %s %s %s = %d%n",
                    resultVariable, operand1, operation, operand2, result);
        }
    }
}
