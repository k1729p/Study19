package kp.math;

import kp.utils.Printer;
import kp.utils.Utils;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.LongAdder;
import java.util.function.IntFunction;
import java.util.stream.IntStream;

/**
 * Randomly generate the {@link BigInteger}.
 */
public class VeryBigIntegerRandomlyGenerated {

    private static final int WORKERS = 5;

    /**
     * Private constructor to prevent instantiation.
     */
    private VeryBigIntegerRandomlyGenerated() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Generate the {@link BigInteger}.
     */
    public static void compute() {

        Printer.print("Randomly generated BigInteger:");
        final LongAdder counter = new LongAdder();
        final Instant startTotal = Instant.now();
        try (ThreadPoolExecutor executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(WORKERS)) {
            final IntFunction<Runnable> mapper = id -> () -> {
                final Instant start = Instant.now();
                final BigInteger bigInteger = new BigInteger(Integer.MAX_VALUE, new SecureRandom());
                final Instant stop = Instant.now();
                Printer.printf("(%1d) bitLength[%2$,d], bitCount[%3$,d], %4$s",
                        id, bigInteger.bitLength(), bigInteger.bitCount(), Utils.formatElapsed(start, stop));
                counter.increment();
            };
            IntStream.rangeClosed(1, WORKERS).mapToObj(mapper).forEach(executor::execute);
            do {
                Utils.sleepMillis(250);
            } while (counter.sum() < WORKERS);
        }
        Printer.printf("Total %s", Utils.formatElapsed(startTotal, Instant.now()));
        Printer.printHor();
    }
}
