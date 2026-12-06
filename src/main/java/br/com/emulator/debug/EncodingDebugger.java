
package br.com.emulator.debug;

public class EncodingDebugger {

    private final boolean enabled;

    public EncodingDebugger(boolean enabled) {
        this.enabled = enabled;
    }

    public void beginInstruction(String instruction) {

        if (!enabled) {
            return;
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println(" ASSEMBLER DEBUG: " + instruction);
        System.out.println("========================================");
    }

    public void logField(String description, long value, int bits) {

        if (!enabled) {
            return;
        }

        String binary = toBinary(value, bits);
        String hexadecimal = toHex(value, bits);

        System.out.printf(
            "%-25s DEC: %-12d HEX: %-12s BIN: %s%n",
            description,
            value,
            hexadecimal,
            binary
        );
    }

    public void logOperation(String description) {

        if (!enabled) {
            return;
        }

        System.out.println();
        System.out.println("  " + description);
    }

    public void endInstruction(int opcode) {

        if (!enabled) {
            return;
        }

        System.out.println("----------------------------------------");
        System.out.printf(
            " OPCODE FINAL: 0x%04X (%d)%n",
            opcode & 0xFFFF,
            opcode & 0xFFFF
        );
        System.out.println("========================================");
    }

    private String toBinary(long value, int bits) {

        if (bits < 1 || bits > 64) {
            throw new IllegalArgumentException(
                "Quantidade de bits inválida: " + bits
            );
        }

        String binary = Long.toBinaryString(value);

        if (binary.length() > bits) {
            binary = binary.substring(binary.length() - bits);
        }

        binary = "0".repeat(bits - binary.length()) + binary;

        StringBuilder formatted = new StringBuilder();

        for (int i = 0; i < binary.length(); i++) {

            if (i > 0 && (binary.length() - i) % 4 == 0) {
                formatted.append(' ');
            }

            formatted.append(binary.charAt(i));
        }

        return formatted.toString();
    }

    private String toHex(long value, int bits) {

        int digits = (bits + 3) / 4;

        return String.format(
            "0x%0" + digits + "X",
            value
        );
    }
}
