package br.com.emulator.memory;

import java.util.Arrays;

public final class Memory {
    public static final int ADDRESS_MASK = 0x00FF_FFFF;
    public static final int MEMORY_SIZE = 1 << 24;
    private final byte[] data = new byte[MEMORY_SIZE];

    private int normalize(int address) { return address & ADDRESS_MASK; }

    private void checkWordAlignment(int address, String access) {
        if ((address & 1) != 0) throw new AddressErrorException(address, access);
    }

    public int readByte(int address) { return data[normalize(address)] & 0xFF; }

    public int readWord(int address) {
        checkWordAlignment(address, "leitura word");
        return (readByte(address) << 8) | readByte(address + 1);
    }

    public int readLong(int address) {
        checkWordAlignment(address, "leitura long");
        return (readWord(address) << 16) | readWord(address + 2);
    }

    public void writeByte(int address, int value) {
        data[normalize(address)] = (byte) value;
    }

    public void writeWord(int address, int value) {
        checkWordAlignment(address, "escrita word");
        writeByte(address, value >>> 8);
        writeByte(address + 1, value);
    }

    public void writeLong(int address, int value) {
        checkWordAlignment(address, "escrita long");
        writeWord(address, value >>> 16);
        writeWord(address + 2, value);
    }

    public void load(int address, byte[] bytes) {
        for (int i = 0; i < bytes.length; i++) writeByte(address + i, bytes[i]);
    }

    public void clear() { Arrays.fill(data, (byte) 0); }
}
