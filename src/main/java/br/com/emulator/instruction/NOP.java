
package br.com.emulator.instruction;

import br.com.emulator.assembler.AssemblyInstruction;
import br.com.emulator.assembler.InstructionEncoder;

public final class NOP implements InstructionEncoder {

    @Override
    public int[] encode(AssemblyInstruction instruction) {

        if (!instruction.operands().isEmpty()) {
            throw new IllegalArgumentException(
                "NOP não recebe operandos."
            );
        }

        return new int[] { 0x4E71 };
    }
}
