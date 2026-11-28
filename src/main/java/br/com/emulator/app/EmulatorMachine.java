package br.com.emulator.app;

import br.com.emulator.cpu.CPU68000;
import br.com.emulator.memory.Memory;
import br.com.emulator.memory.MemoryBus;

public final class EmulatorMachine {
    public static final int PROGRAM_START = 0x00000100;
    private final Memory memory = new Memory();
    private final MemoryBus bus = new MemoryBus(memory);
    private final CPU68000 cpu = new CPU68000(bus);

    public EmulatorMachine() { loadDemo(); }

    public void loadDemo() {
        memory.clear();
        // MOVEQ #10,D0 ; MOVEQ #20,D1 ; ADD.L D0,D1 ; STOP #$2700
        int[] words = { 0x700A, 0x7214, 0xD280, 0x4E72, 0x2700 };
        for (int i = 0; i < words.length; i++)
            bus.writeWord(PROGRAM_START + i * 2, words[i]);
        cpu.reset(PROGRAM_START, 0x00FF_FF00);
    }

    public Memory memory() { return memory; }
    public MemoryBus bus() { return bus; }
    public CPU68000 cpu() { return cpu; }
}
