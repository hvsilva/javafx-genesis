
package br.com.emulator.instruction;

public final class OperandUtils {

	private OperandUtils() {
	}

	public static int parseDataRegister(String operand) {

		String value = operand.trim().toUpperCase();

		if (!value.matches("D[0-7]")) {
			throw new IllegalArgumentException("Registrador de dados inválido: " + operand);
		}

		return value.charAt(1) - '0';
	}

	public static int parseImmediate(String operand) {

		String value = operand.trim();

		if (!value.startsWith("#")) {
			throw new IllegalArgumentException("Era esperado um valor imediato: " + operand);
		}

		String number = value.substring(1).trim();

		try {
			if (number.startsWith("$")) {
				return Integer.parseInt(number.substring(1), 16);
			}

			if (number.startsWith("0x") || number.startsWith("0X")) {
				return Integer.parseInt(number.substring(2), 16);
			}

			return Integer.parseInt(number);

		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Valor imediato inválido: " + operand, e);
		}
	}
}
