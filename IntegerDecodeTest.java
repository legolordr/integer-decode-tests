public class IntegerDecodeTest {
    public static void main(String[] args) {
        expectValue("42", 42);
        expectValue("-42", -42);
        expectValue("+42", 42);
        expectValue("0x2A", 42);
        expectValue("0X2a", 42);
        expectValue("#2A", 42);
        expectValue("052", 42);
        expectValue("0", 0);
        expectValue("-0", 0);
        expectValue("2147483647", Integer.MAX_VALUE);
        expectValue("-2147483648", Integer.MIN_VALUE);
        expectValue("-0x80000000", Integer.MIN_VALUE);

        expectException("", NumberFormatException.class);
        expectException("0x-2A", NumberFormatException.class);
        expectException("#+2A", NumberFormatException.class);
        expectException("08", NumberFormatException.class);
        expectException(" 42", NumberFormatException.class);
        expectException("1_000", NumberFormatException.class);
        expectException("0x", NumberFormatException.class);
        expectException("+", NumberFormatException.class);
        expectException("2147483648", NumberFormatException.class);
        expectException("-2147483649", NumberFormatException.class);
        expectException(null, NullPointerException.class);

        System.out.println("All tests passed.");
    }

    private static void expectValue(String input, int expected) {
        int actual = Integer.decode(input);
        if (actual != expected) {
            throw new AssertionError("Input [" + input + "]: expected "
                    + expected + ", got " + actual);
        }
    }

    private static void expectException(String input, Class<? extends RuntimeException> expected) {
        try {
            Integer.decode(input);
        } catch (RuntimeException actual) {
            if (actual.getClass() == expected) {
                return;
            }
            throw new AssertionError("Input [" + input + "]: expected "
                    + expected.getSimpleName() + ", got " + actual.getClass().getSimpleName(), actual);
        }
        throw new AssertionError("Input [" + input + "]: expected " + expected.getSimpleName());
    }
}
