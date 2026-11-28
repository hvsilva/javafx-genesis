package br.com.emulator.cpu;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegisterBankTest {
    @Test void byteWritePreservesUpperBits() {
        RegisterBank r = new RegisterBank();
        r.setData(0, 0x12345678);
        r.setData(0, 0xAA, 1);
        assertEquals(0x123456AA, r.getData(0));
    }

    @Test void wordWritePreservesUpperBits() {
        RegisterBank r = new RegisterBank();
        r.setData(0, 0x12345678);
        r.setData(0, 0xABCD, 2);
        assertEquals(0x1234ABCD, r.getData(0));
    }

    @Test void switchesStackPointerBanks() {
        RegisterBank r = new RegisterBank();
        r.setSSP(0x00FFFE00);
        r.setUSP(0x1000);
        r.setSupervisor(false);
        assertEquals(0x1000, r.getAddress(7));
        r.setSupervisor(true);
        assertEquals(0x00FFFE00, r.getAddress(7));
    }
}
