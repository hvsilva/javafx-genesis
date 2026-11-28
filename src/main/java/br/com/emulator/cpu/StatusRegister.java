package br.com.emulator.cpu;

public final class StatusRegister {
    private int value = 0x2700;

    public int getValue() { return value & 0xFFFF; }
    public void setValue(int value) { this.value = value & 0xFFFF; }
    public boolean isSupervisor() { return (value & 0x2000) != 0; }
    public void setSupervisor(boolean enabled) { setFlag(0x2000, enabled); }
    public int getInterruptMask() { return (value >>> 8) & 7; }
    public void setInterruptMask(int mask) {
        value = (value & ~0x0700) | ((mask & 7) << 8);
    }
    public boolean isX() { return flag(0x10); }
    public boolean isN() { return flag(0x08); }
    public boolean isZ() { return flag(0x04); }
    public boolean isV() { return flag(0x02); }
    public boolean isC() { return flag(0x01); }
    public void setX(boolean v) { setFlag(0x10, v); }
    public void setN(boolean v) { setFlag(0x08, v); }
    public void setZ(boolean v) { setFlag(0x04, v); }
    public void setV(boolean v) { setFlag(0x02, v); }
    public void setC(boolean v) { setFlag(0x01, v); }

    public void setArithmeticFlags(boolean n, boolean z, boolean v, boolean c) {
        setN(n); setZ(z); setV(v); setC(c);
    }
    private boolean flag(int mask) { return (value & mask) != 0; }
    private void setFlag(int mask, boolean enabled) {
        value = enabled ? value | mask : value & ~mask;
        value &= 0xFFFF;
    }
}
