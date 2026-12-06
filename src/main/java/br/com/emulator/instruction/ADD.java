
package br.com.emulator.instruction;

import br.com.emulator.assembler.AssemblyInstruction;
import br.com.emulator.assembler.InstructionEncoder;

public final class ADD implements InstructionEncoder {

	@Override
	public int[] encode(AssemblyInstruction instruction) {
		
		//1101 DDD 1 10 000 SSS

		if (instruction.operands().size() != 2) {
			throw new IllegalArgumentException("ADD.L exige dois registradores: Dm,Dn.");
		}

		int source = OperandUtils.parseDataRegister(instruction.operands().get(0));

		int destination = OperandUtils.parseDataRegister(instruction.operands().get(1));

		int opcode = 0xD080 | (destination << 9) | source;

		return new int[] { opcode };
	}
}
