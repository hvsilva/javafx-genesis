
package br.com.emulator.instruction;

import br.com.emulator.assembler.AssemblyInstruction;
import br.com.emulator.assembler.InstructionEncoder;

public final class SUB implements InstructionEncoder {

    @Override
    public int[] encode(AssemblyInstruction instruction) {

        if (instruction.operands().size() != 2) {
            throw new IllegalArgumentException(
                "SUB.L exige dois registradores."
            );
        }

        int source = OperandUtils.parseDataRegister(
            instruction.operands().get(0)
        );

        int destination = OperandUtils.parseDataRegister(
            instruction.operands().get(1)
        );

        // SUB.L Dm,Dn
        int opcode = 0x9080
            | (destination << 9)
            | source;

        return new int[] { opcode };
    }
}
