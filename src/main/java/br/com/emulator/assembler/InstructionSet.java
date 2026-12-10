
package br.com.emulator.assembler;

import java.util.HashMap;
import java.util.Map;

import br.com.emulator.debug.EncodingDebugger;
import br.com.emulator.instruction.ADD;
import br.com.emulator.instruction.MOVEQ;
import br.com.emulator.instruction.NOP;
import br.com.emulator.instruction.STOP;
import br.com.emulator.instruction.SUB;

public final class InstructionSet {

	private final Map<String, InstructionEncoder> encoders = new HashMap<>();
	
	EncodingDebugger debugger = new EncodingDebugger(true);

	public InstructionSet() {
		registerDefaults();
	}

	private void registerDefaults() {
		register("MOVEQ", new MOVEQ(debugger));
		register("ADD.L", new ADD());
		register("STOP",  new STOP());
		register("NOP",   new NOP());
		register("SUB.L", new SUB());
	}

	public void register(String mnemonic, InstructionEncoder encoder) {

		String key = mnemonic.toUpperCase();

		if (encoders.containsKey(key)) {
			throw new IllegalArgumentException("Instrução já registrada: " + key);
		}

		encoders.put(key, encoder);
	}

	public InstructionEncoder find(String mnemonic) {
		return encoders.get(mnemonic.toUpperCase());
	}

	public boolean supports(String mnemonic) {
		return encoders.containsKey(mnemonic.toUpperCase());
	}
}
