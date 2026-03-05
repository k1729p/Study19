package kp.math;

import kp.utils.Printer;
import kp.utils.Utils;

import java.math.BigInteger;
import java.time.Instant;

/**
 * Research class for raising a {@link BigInteger} to specified exponents.
 */
public final class VeryBigIntegerRaised {

    private static final boolean SKIP_LONG_TIME_COMPUTING_FLAG = true;
    private static final boolean BASE_36_FLAG = false;
    /*-
     * The base36 length with max exponent: 415 380 039.
     * It was created in 2 hours 15 minutes.
     */
    private static final long[] VALUES = {
            2L,
            0x8000L, /*-            Short.MAX_VALUE + 1      */
            0x80000000L, /*-      Integer.MAX_VALUE + 1      */
            0x800000000000000L, /*- (Long.MAX_VALUE + 1) / 2 */
            3L,
            9L,
            17L,
    };
    private static final int[] EXPONENTS = {
            0xF,
            0xFF,
            0xFFF,
            0xFFFF,
            0xFFFFF,
            0xFFFFFF,
            0xFFFFFFF,
            0x7FFFFFFF - 1,/*- Integer.MAX_VALUE - 1 */
    };

    /**
     * Private constructor to prevent instantiation.
     */
    private VeryBigIntegerRaised() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Computes and prints the results of raising {@link BigInteger} values to different exponents.
     */
    public static void compute() {

        for (long value : VALUES) {
            final BigInteger bigInteger = BigInteger.valueOf(value);
            Printer.printf("▼▼▼ Raising BigInteger with value DEC[%1$,23d]/HEX[%1$15X] ▼▼▼", bigInteger);
            compute(value, bigInteger);
            Printer.print("▲".repeat(96));
        }
        Printer.printHor();
    }

    /**
     * Raises a {@link BigInteger} to different exponents and prints the results.
     *
     * @param valueToCheck the value to check
     * @param bigInteger   the {@link BigInteger} instance
     */
    private static void compute(long valueToCheck, BigInteger bigInteger) {

        for (int exponent : EXPONENTS) {
            if (shouldSkipComputation(valueToCheck, exponent)) {
                return;
            }
            computeWithExponent(bigInteger, exponent);
        }
    }

    /**
     * Checks if the computation should be skipped based on the value and exponent.
     *
     * @param valueToCheck the value to check
     * @param exponent     the exponent to check
     * @return true if the computation should be skipped, false otherwise
     */
    private static boolean shouldSkipComputation(long valueToCheck, int exponent) {

        return SKIP_LONG_TIME_COMPUTING_FLAG &&
               ((valueToCheck == VALUES[4] || valueToCheck == VALUES[5] || valueToCheck == VALUES[6]) &&
                exponent == EXPONENTS[5]);
    }

    /**
     * Raises a {@link BigInteger} to a specified exponent and prints the results.
     *
     * @param bigInteger the {@link BigInteger} instance
     * @param exponent   the exponent to raise the {@link BigInteger} to
     */
    private static void computeWithExponent(BigInteger bigInteger, int exponent) {

        Instant start = Instant.now();
        try {
            final BigInteger veryBigInteger = bigInteger.pow(exponent);
            Printer.printf("►exponent[%1$,13d]/[%1$8X]◄", exponent);
            Printer.printf("bitLength[%,13d], bitCount[%,13d], ",
                    veryBigInteger.bitLength(), veryBigInteger.bitCount());
            Printer.print(Utils.formatElapsed(start, Instant.now()));

            if (BASE_36_FLAG) {
                start = Instant.now();
                String base36 = veryBigInteger.toString(Character.MAX_RADIX);
                Printer.printf("base36 length[%d], %s",
                        base36.length(), Utils.formatElapsed(start, Instant.now()));
            }
        } catch (Exception ex) {
            Printer.printf(" exponent[%1$,13d]/[%1$8X]\nEXCEPTION\t\t\t\t[%2$s]", exponent, ex.getMessage());
        }
    }
}