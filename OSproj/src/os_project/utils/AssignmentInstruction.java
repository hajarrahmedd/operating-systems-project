package os_project.utils;

import os_project.memory.Memory;

public class AssignmentInstruction extends Instruction {

    private final String variable;
    private final int value;

    public AssignmentInstruction(String variable, int value) {
        this.variable = variable;
        this.value = value;
    }

    @Override
    public void execute(Memory memory) {

        if (memory.load(variable) != value) {
            memory.store(variable, value);  
        }
    }
}