package br.com.emulator.memory;

public final class MemoryBus {
	private final Memory memory;

	public MemoryBus(Memory memory) {
		this.memory = memory;
	}

	public int readByte(int address) {
		return memory.readByte(address);
	}

	public int readWord(int address) {
		return memory.readWord(address);
	}

	public int readLong(int address) {
		return memory.readLong(address);
	}

	public void writeByte(int address, int value) {
		memory.writeByte(address, value);
	}

	public void writeWord(int address, int value) {
		memory.writeWord(address, value);
	}

	public void writeLong(int address, int value) {
		memory.writeLong(address, value);
	}

	public void load(int address, byte[] bytes) {
		memory.load(address, bytes);
	}
}
