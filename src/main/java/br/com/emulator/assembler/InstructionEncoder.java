
package br.com.emulator.assembler;

@FunctionalInterface
public interface InstructionEncoder {

	/**
	 * Converte uma instrução Assembly em palavras de 16 bits.
	 */
	 int[] encode(AssemblyInstruction instruction);
}
