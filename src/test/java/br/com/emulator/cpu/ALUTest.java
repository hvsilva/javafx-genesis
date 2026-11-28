package br.com.emulator.cpu;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ALUTest {
    private final ALU alu = new ALU();

    @Test void addsLongValues() {
        ALU.Result r = alu.add(10, 20, 4);
        assertEquals(30, r.value());
        assertFalse(r.zero());
    }

    @Test void detectsByteOverflow() {
        ALU.Result r = alu.add(127, 1, 1);
        assertEquals(128, r.value());
        assertTrue(r.negative());
        assertTrue(r.overflow());
    }

    @Test void detectsCarry() {
        ALU.Result r = alu.add(255, 1, 1);
        assertEquals(0, r.value());
        assertTrue(r.zero());
        assertTrue(r.carry());
    }
}
