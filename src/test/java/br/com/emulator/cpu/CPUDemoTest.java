package br.com.emulator.cpu;

import br.com.emulator.app.EmulatorMachine;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CPUDemoTest {
    @Test void demoProgramAddsTenAndTwenty() {
        EmulatorMachine machine = new EmulatorMachine();
        CPU68000 cpu = machine.cpu();

        while (!cpu.isStopped()) cpu.step();

        assertEquals(10, cpu.registers().getData(0));
        assertEquals(30, cpu.registers().getData(1));
        assertTrue(cpu.isStopped());
        assertEquals(4, cpu.instructionCount());
    }
}
