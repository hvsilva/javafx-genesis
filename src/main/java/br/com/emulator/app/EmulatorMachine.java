
package br.com.emulator.app;

import br.com.emulator.assembler.Assembler;
import br.com.emulator.cpu.CPU68000;
import br.com.emulator.memory.Memory;
import br.com.emulator.memory.MemoryBus;

public final class EmulatorMachine {

	public static final int PROGRAM_START = 0x00000100;

	private static final int INITIAL_STACK_POINTER = 0x00FF_FF00;

	private final Memory memory = new Memory();
	private final MemoryBus bus = new MemoryBus(memory);
	private final CPU68000 cpu = new CPU68000(bus);
	private final Assembler assembler = new Assembler();

	public EmulatorMachine() {
		loadDemo();
	}

	/**
	 * Programa Assembly de demonstração.
	 */
	public void loadDemo() {

		String source = """
				MOVEQ #10,D0
				MOVEQ #20,D1
				ADD.L D0,D1
				STOP #$2700
				""";

		loadAssembly(source);
	}

	/**
	 * Recebe Assembly, monta e carrega na memória.
	 */
	public void loadAssembly(String source) {

		// 1. Converte Assembly em código de máquina.
		byte[] machineCode = assembler.assemble(source, PROGRAM_START);

		// 2. Limpa a memória.
		memory.clear();

		// 3. Escreve os bytes gerados na memória.
		for (int i = 0; i < machineCode.length; i++) {

			bus.writeByte(PROGRAM_START + i, machineCode[i] & 0xFF);
		}

		// 4. Inicializa a CPU uma única vez.
		cpu.reset(PROGRAM_START, INITIAL_STACK_POINTER);
	}

	public void reset() {

		memory.clear();

		cpu.reset(PROGRAM_START, INITIAL_STACK_POINTER);
	}

	public Memory memory() {
		return memory;
	}

	public MemoryBus bus() {
		return bus;
	}

	public CPU68000 cpu() {
		return cpu;
	}
}
