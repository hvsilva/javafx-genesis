package br.com.emulator.cpu;

public final class ALU {
    public record Result(int value, boolean negative, boolean zero,
                         boolean overflow, boolean carry) {}

    private long mask(int bytes) {
        return switch (bytes) {
            case 1 -> 0xFFL;
            case 2 -> 0xFFFFL;
            case 4 -> 0xFFFF_FFFFL;
            default -> throw new IllegalArgumentException("Tamanho inválido");
        };
    }

    private long sign(int bytes) {
        return switch (bytes) {
            case 1 -> 0x80L;
            case 2 -> 0x8000L;
            case 4 -> 0x8000_0000L;
            default -> throw new IllegalArgumentException("Tamanho inválido");
        };
    }

    public Result add(int a, int b, int bytes) {
        long m = mask(bytes), s = sign(bytes);
        long x = Integer.toUnsignedLong(a) & m;
        long y = Integer.toUnsignedLong(b) & m;
        long r = (x + y) & m;
        boolean carry = x + y > m;
        boolean overflow = ((~(x ^ y) & (x ^ r) & s) != 0);
        return result(r, bytes, overflow, carry);
    }

    public Result sub(int a, int b, int bytes) {
        long m = mask(bytes), s = sign(bytes);
        long x = Integer.toUnsignedLong(a) & m;
        long y = Integer.toUnsignedLong(b) & m;
        long r = (x - y) & m;
        boolean borrow = x < y;
        boolean overflow = (((x ^ y) & (x ^ r) & s) != 0);
        return result(r, bytes, overflow, borrow);
    }

    public Result and(int a, int b, int bytes) {
        return result((Integer.toUnsignedLong(a) & Integer.toUnsignedLong(b)) & mask(bytes),
                bytes, false, false);
    }

    private Result result(long value, int bytes, boolean overflow, boolean carry) {
        long r = value & mask(bytes);
        return new Result((int) r, (r & sign(bytes)) != 0, r == 0, overflow, carry);
    }
}
