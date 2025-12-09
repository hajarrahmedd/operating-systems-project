package os_project.process;

import os_project.utils.Instruction;
import os_project.memory.Memory;
import java.util.List;

public class Process {

    private int processId;
    private List<Instruction> instructions;
    private int instructionPointer;  

    public Process(int processId, List<Instruction> instructions) {
        this.processId = processId;
        this.instructions = instructions;
        this.instructionPointer = 0;  
    }

    public int getProcessId() {
        return processId;
    }

    public boolean isComplete() {
        return instructionPointer >= instructions.size();
    }

    public void execute(Memory memory, int quantum) {
        int executedCycles = 0;
        while (executedCycles < quantum && instructionPointer < instructions.size()) {
            Instruction currentInstruction = instructions.get(instructionPointer);
            currentInstruction.execute(memory); 
            instructionPointer++;  
            executedCycles++;
        }
    }
}