package br.com.emulator.cpu;

import br.com.emulator.memory.MemoryBus;

public final class InstructionDecoder {
    private final MemoryBus bus;
    public InstructionDecoder(MemoryBus bus) { this.bus = bus; }

    public DecodedInstruction decode(int pc) {
        int opcode = bus.readWord(pc);
        int next = pc + 2;

        if (opcode == 0x4E71)
            return new DecodedInstruction(pc, opcode, "NOP", 0, 0, 0, 2, 0);

        if (opcode == 0x4E72) {
            int immediate = bus.readWord(next);
            return new DecodedInstruction(pc, opcode, "STOP", 0, 0, immediate, 4, 0);
        }

        if (opcode == 0x4E75)
            return new DecodedInstruction(pc, opcode, "RTS", 0, 0, 0, 2, 0);

        if (opcode == 0x4EF9) {
            int target = bus.readLong(next);
            return new DecodedInstruction(pc, opcode, "JMP.L", 0, 0, 0, 6, target);
        }

        if ((opcode & 0xF100) == 0x7000) {
            int reg = (opcode >>> 9) & 7;
            int immediate = (byte) (opcode & 0xFF);
            return new DecodedInstruction(pc, opcode, "MOVEQ", reg, 0, immediate, 2, 0);
        }

        if ((opcode & 0xF1FF) == 0x203C) {
            int reg = (opcode >>> 9) & 7;
            int immediate = bus.readLong(next);
            return new DecodedInstruction(pc, opcode, "MOVE.L #imm", reg, 0, immediate, 6, 0);
        }

        if ((opcode & 0xFFF8) == 0x4280)
            return new DecodedInstruction(pc, opcode, "CLR.L", opcode & 7, 0, 0, 2, 0);

        if ((opcode & 0xF1F8) == 0xD080) {
            int dst = (opcode >>> 9) & 7;
            int src = opcode & 7;
            return new DecodedInstruction(pc, opcode, "ADD.L", dst, src, 0, 2, 0);
        }

        if ((opcode & 0xF1F8) == 0x9080) {
            int dst = (opcode >>> 9) & 7;
            int src = opcode & 7;
            return new DecodedInstruction(pc, opcode, "SUB.L", dst, src, 0, 2, 0);
        }

        if ((opcode & 0xF1F8) == 0xB080) {
            int dst = (opcode >>> 9) & 7;
            int src = opcode & 7;
            return new DecodedInstruction(pc, opcode, "CMP.L", dst, src, 0, 2, 0);
        }

        throw new IllegalArgumentException(String.format(
                "Opcode não implementado: %04X no endereço %08X", opcode, pc));
    }
}
