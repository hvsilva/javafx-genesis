
package br.com.emulator.assembler;

import java.util.List;

public record AssemblyInstruction(String mnemonic, List<String> operands, int lineNumber) {
}
