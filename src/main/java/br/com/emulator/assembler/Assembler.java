
package br.com.emulator.assembler;

import java.io.ByteArrayOutputStream;

public final class Assembler {

	private final InstructionParser parser;
	private final InstructionSet instructionSet;
	 

	public Assembler() {
		this.parser = new InstructionParser();
		this.instructionSet = new InstructionSet();
	}

	public Assembler(InstructionParser parser, InstructionSet instructionSet) {
		this.parser = parser;
		this.instructionSet = instructionSet;
	}

	public byte[] assemble(String source, int startAddress) {

		if (source == null || source.isBlank()) {
			throw new IllegalArgumentException("O código Assembly não pode estar vazio.");
		}

		if ((startAddress & 1) != 0) {
			throw new IllegalArgumentException("O endereço inicial deve ser par.");
		}

		ByteArrayOutputStream output = new ByteArrayOutputStream();

		String[] lines = source.split("\\R");

		for (int i = 0; i < lines.length; i++) {

			AssemblyInstruction instruction;

			try {
				instruction = parser.parse(lines[i], i + 1);

				if (instruction == null) {
					continue;
				}

				InstructionEncoder encoder = instructionSet.find(instruction.mnemonic());

				if (encoder == null) {
					throw new IllegalArgumentException("Instrução não suportada: " + instruction.mnemonic());
				}

				int[] words = encoder.encode(instruction);

				for (int word : words) {
					writeWord(output, word);
				}

			} catch (IllegalArgumentException e) {

				throw new IllegalArgumentException("Erro na linha " + (i + 1) + ": " + e.getMessage(), e);
			}
		}

		if (output.size() == 0) {
			throw new IllegalArgumentException("Nenhuma instrução válida encontrada.");
		}

		return output.toByteArray();
	}

	private void writeWord(ByteArrayOutputStream output, int value) {

		if (value < 0 || value > 0xFFFF) {
			throw new IllegalArgumentException("Palavra de máquina fora do intervalo de 16 bits.");
		}

		output.write((value >>> 8) & 0xFF);
		output.write(value & 0xFF);
	}

	public InstructionSet instructionSet() {
		return instructionSet;
	}
}
