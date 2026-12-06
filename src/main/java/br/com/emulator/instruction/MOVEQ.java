
package br.com.emulator.instruction;

import br.com.emulator.assembler.AssemblyInstruction;
import br.com.emulator.assembler.InstructionEncoder;
import br.com.emulator.debug.EncodingDebugger;


/*Como o Motorola 68000 representa a instrução MOVEQ?
Agora vem a parte mais importante.

O processador Motorola 68000 possui um formato definido para cada instrução.

No caso do MOVEQ, o formato do opcode é: 0111 RRR 0 IIIIIIII*/


/*1. Assembly versus código de máquina
Existem três representações que precisamos distinguir:
Representação	Exemplo
Linguagem Assembly	MOVEQ #10,D0
Opcode hexadecimal	0x700A
Bits (binário)	0111 0000 0000 1010

As três representam a mesma instrução.
2. Como o 68000 interpreta 0x700A?
A instrução MOVEQ possui um formato de 16 bits:*/

/*Interpretando:
- 0111: identifica a instrução MOVEQ.
- 0: bit fixo da instrução.
- 000: identifica o registrador D0.
- 00001010: valor imediato 10.*/

public final class MOVEQ implements InstructionEncoder {
	
    private final EncodingDebugger debugger;

    // Construtor normal: sem Debug
    public MOVEQ() {
        this.debugger = null;
    }

    // Construtor opcional: com Debug
    public MOVEQ(EncodingDebugger debugger) {
        this.debugger = debugger;
    }

	@Override
	public int[] encode(AssemblyInstruction instruction) {
		
		//Instrução completa : 0111 RRR 0 IIIIIIII		
		//Binário            : 0111 0000 0000 1010
		//Opcode hexadecimal : 0x700A

		if (instruction.operands().size() != 2) {
			throw new IllegalArgumentException("MOVEQ exige dois operandos: #valor,Dn.");
		}

		int immediate = OperandUtils.parseImmediate(instruction.operands().get(0));

		int register = OperandUtils.parseDataRegister(instruction.operands().get(1));

		if (immediate < -128 || immediate > 127) {
			throw new IllegalArgumentException("MOVEQ aceita valores entre -128 e 127.");
		}

		 // 1. Opcode base do MOVEQ
	    int baseOpcode = 0x7000;

	    // 2. Desloca o número do registrador para os bits 11-9
	    int registerBits = register << 9;

	    // 3. Mantém somente os 8 bits do valor imediato
	    int immediateBits = immediate & 0xFF;

	    // 4. Combina os campos para formar o opcode
	    int opcode = baseOpcode | registerBits | immediateBits;
	    
		debugger.logField("Opcode base", baseOpcode, 16);
//		debugger.logField("Register deslocado", registerBits, 16);
//		debugger.logField("Immediate mascarado", immediateBits, 16);
//	    
//		// Combinação dos campos
//		debugger.logOperation("Combinando os campos com OR (|)");
//		
//		debugger.logField("Opcode resultante", opcode, 16);
//
		debugger.endInstruction(opcode);

		return new int[] { opcode };
	}
}
