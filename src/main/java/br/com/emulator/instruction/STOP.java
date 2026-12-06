
package br.com.emulator.instruction;

import br.com.emulator.assembler.AssemblyInstruction;
import br.com.emulator.assembler.InstructionEncoder;

public final class STOP implements InstructionEncoder {

	@Override
	public int[] encode(AssemblyInstruction instruction) {

		if (instruction.operands().size() != 1) {
			throw new IllegalArgumentException("STOP exige um operando imediato.");
		}

		int immediate = OperandUtils.parseImmediate(instruction.operands().get(0));

		if (immediate < 0 || immediate > 0xFFFF) {
			throw new IllegalArgumentException("STOP exige um valor de 16 bits.");
		}

		return new int[] { 0x4E72, immediate };
	}
}
