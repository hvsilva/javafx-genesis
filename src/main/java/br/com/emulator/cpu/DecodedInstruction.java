package br.com.emulator.cpu;

public record DecodedInstruction(int address, int opcode, String mnemonic,
                                 int register, int sourceRegister, int immediate,
                                 int length, int targetAddress) {}
