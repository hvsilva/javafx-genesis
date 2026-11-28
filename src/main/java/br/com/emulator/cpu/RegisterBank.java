package br.com.emulator.cpu;

import java.util.Arrays;

public final class RegisterBank {
    private final int[] data = new int[8];
    private final int[] address = new int[8];
    private int pc;
    private int usp;
    private int ssp;
    private boolean supervisor = true;

    public void reset() {
        Arrays.fill(data,  0);
        Arrays.fill(address, 0);
        pc = 0; usp = 0; ssp = 0; supervisor = true;
    }

    private void check(int index) {
        if (index < 0 || index > 7) throw new IndexOutOfBoundsException("Registrador: " + index);
    }

    public int getData(int n) { check(n); return data[n]; }
    public void setData(int n, int value) { check(n); data[n] = value; }
    public int getAddress(int n) { check(n); return address[n]; }
    public void setAddress(int n, int value) { check(n); address[n] = value; }

    public int getData(int n, int bytes) {
        int value = getData(n);
        return switch (bytes) {
            case 1 -> value & 0xFF;
            case 2 -> value & 0xFFFF;
            case 4 -> value;
            default -> throw new IllegalArgumentException("Tamanho inválido");
        };
    }

    public void setData(int n, int value, int bytes) {
        int old = getData(n);
        switch (bytes) {
            case 1 -> data[n] = (old & 0xFFFF_FF00) | (value & 0xFF);
            case 2 -> data[n] = (old & 0xFFFF_0000) | (value & 0xFFFF);
            case 4 -> data[n] = value;
            default -> throw new IllegalArgumentException("Tamanho inválido");
        }
    }

    public int getPC() { return pc; }
    public void setPC(int value) { pc = value & 0xFFFF_FFFF; }
    public void incrementPC(int bytes) { pc += bytes; }

    public boolean isSupervisor() { return supervisor; }
    public int getUSP() { return supervisor ? usp : address[7]; }
    public int getSSP() { return supervisor ? address[7] : ssp; }

    public void setUSP(int value) {
        usp = value;
        if (!supervisor) address[7] = value;
    }

    public void setSSP(int value) {
        ssp = value;
        if (supervisor) address[7] = value;
    }

    public void setSupervisor(boolean enabled) {
        if (supervisor == enabled) return;
        if (supervisor) {
            ssp = address[7];
            address[7] = usp;
        } else {
            usp = address[7];
            address[7] = ssp;
        }
        supervisor = enabled;
    }
}
