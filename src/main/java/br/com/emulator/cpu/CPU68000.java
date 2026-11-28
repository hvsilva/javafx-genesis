package br.com.emulator.cpu;

import br.com.emulator.memory.MemoryBus;
import java.util.ArrayList;
import java.util.List;

public final class CPU68000 {
    private final RegisterBank registers = new RegisterBank();
    private final StatusRegister sr = new StatusRegister();
    private final ALU alu = new ALU();
    private final MemoryBus bus;
    private final InstructionDecoder decoder;
    private final List<String> history = new ArrayList<>();
    private boolean stopped;
    private long instructionCount;
    private String lastInstruction = "—";

    public CPU68000(MemoryBus bus) {
        this.bus = bus;
        this.decoder = new InstructionDecoder(bus);
    }

    public void reset(int initialPC, int initialSP) {
        registers.reset();
        sr.setValue(0x2700);
        registers.setSSP(initialSP);
        registers.setPC(initialPC);
        stopped = false;
        instructionCount = 0;
        history.clear();
        lastInstruction = "—";
    }

    public void step() {
        if (stopped) return;
        int pc = registers.getPC();
        DecodedInstruction ins = decoder.decode(pc);
        registers.setPC(pc + ins.length());

        switch (ins.mnemonic()) {
            case "NOP" -> { }
            case "MOVEQ" -> {
                registers.setData(ins.register(), ins.immediate());
                setLogicFlags(ins.immediate(), 4);
            }
            case "MOVE.L #imm" -> {
                registers.setData(ins.register(), ins.immediate());
                setLogicFlags(ins.immediate(), 4);
            }
            case "CLR.L" -> {
                registers.setData(ins.register(), 0);
                setLogicFlags(0, 4);
            }
            case "ADD.L" -> {
                int a = registers.getData(ins.register());
                int b = registers.getData(ins.sourceRegister());
                ALU.Result r = alu.add(a, b, 4);
                registers.setData(ins.register(), r.value());
                sr.setArithmeticFlags(r.negative(), r.zero(), r.overflow(), r.carry());
                sr.setX(r.carry());
            }
            case "SUB.L" -> {
                int a = registers.getData(ins.register());
                int b = registers.getData(ins.sourceRegister());
                ALU.Result r = alu.sub(a, b, 4);
                registers.setData(ins.register(), r.value());
                sr.setArithmeticFlags(r.negative(), r.zero(), r.overflow(), r.carry());
                sr.setX(r.carry());
            }
            case "CMP.L" -> {
                int a = registers.getData(ins.register());
                int b = registers.getData(ins.sourceRegister());
                ALU.Result r = alu.sub(a, b, 4);
                sr.setArithmeticFlags(r.negative(), r.zero(), r.overflow(), r.carry());
            }
            case "JMP.L" -> registers.setPC(ins.targetAddress());
            case "STOP" -> {
                if (!sr.isSupervisor())
                    throw new IllegalStateException("STOP requer modo supervisor");
                sr.setValue(ins.immediate());
                registers.setSupervisor(sr.isSupervisor());
                stopped = true;
            }
            case "RTS" -> {
                int sp = registers.getAddress(7);
                int target = bus.readLong(sp);
                registers.setAddress(7, sp + 4);
                registers.setPC(target);
            }
            default -> throw new IllegalStateException("Instrução sem executor: " + ins.mnemonic());
        }

        instructionCount++;
        lastInstruction = String.format("%08X: %s", pc, ins.mnemonic());
        history.add(lastInstruction);
        if (history.size() > 200) history.remove(0);
    }

    private void setLogicFlags(int value, int bytes) {
        boolean negative = value < 0;
        boolean zero = value == 0;
        sr.setN(negative);
        sr.setZ(zero);
        sr.setV(false);
        sr.setC(false);
    }

    public RegisterBank registers() { return registers; }
    public StatusRegister status() { return sr; }
    public boolean isStopped() { return stopped; }
    public long instructionCount() { return instructionCount; }
    public String lastInstruction() { return lastInstruction; }
    public List<String> history() { return List.copyOf(history); }
}
