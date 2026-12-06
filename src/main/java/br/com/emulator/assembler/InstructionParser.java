
package br.com.emulator.assembler;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class InstructionParser {

	private static final Pattern INSTRUCTION_PATTERN = Pattern.compile("^([A-Z][A-Z0-9]*(?:\\.[A-Z])?)\\s*(.*)$",
			Pattern.CASE_INSENSITIVE);

	public AssemblyInstruction parse(String line, int lineNumber) {

		String source = removeComment(line).trim();

		if (source.isEmpty()) {
			return null;
		}

		Matcher matcher = INSTRUCTION_PATTERN.matcher(source);

		if (!matcher.matches()) {
			throw new IllegalArgumentException("Sintaxe inválida: " + source);
		}

		String mnemonic = matcher.group(1).toUpperCase();
		String operandText = matcher.group(2).trim();

		List<String> operands = parseOperands(operandText);

		return new AssemblyInstruction(mnemonic, operands, lineNumber);
	}

	private String removeComment(String line) {

		int index = line.indexOf(';');

		return index >= 0 ? line.substring(0, index) : line;
	}
	
	private List<String> parseOperands(String text) {

		List<String> operands = new ArrayList<>();

		if (text.isBlank()) {
			return operands;
		}

		for (String operand : text.split(",")) {

			String value = operand.trim();

			if (value.isEmpty()) {
				throw new IllegalArgumentException("Operando vazio.");
			}

			operands.add(value.toUpperCase());
		}

		return operands;
	}

}
