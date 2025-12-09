package os_project.utils;

import os_project.memory.Memory;

public class PrintInstruction extends Instruction {
    
    private String variable;

    public PrintInstruction(String variable) {
        this.variable = variable;
    }

    @Override
    public void execute(Memory memory) {
        int value = memory.load(variable);  
        System.out.println(variable + " = " + value);  
    }

    @Override
    public String toString() {
        return "Print " + variable;
    }
}
