package kp.math;

import kp.utils.Printer;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Segregates the even and the odd numbers.
 */
public class EvenAndOddNumbers {

    /**
     * Private constructor to prevent instantiation.
     */
    private EvenAndOddNumbers() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Segregates the even and the odd numbers.
     */
    public static void segregate() {

        final Map<Boolean, List<Integer>> segregatedNumbers = IntStream.rangeClosed(1, 5).boxed()
                .collect(Collectors.partitioningBy(number -> number % 2 == 0));
        Printer.printf("Evens%s, odds%s", segregatedNumbers.get(Boolean.TRUE), segregatedNumbers.get(Boolean.FALSE));
        Printer.printHor();
    }
}
