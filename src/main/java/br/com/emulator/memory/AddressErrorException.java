package br.com.emulator.memory;

public class AddressErrorException extends RuntimeException {
    public AddressErrorException(int address, String access) {
        super("Address error em " + access + " no endereço 0x"
                + String.format("%08X", address));
    }
}
