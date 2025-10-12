package org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test; // JUnit 5 import
import org.testng.Assert;         // TestNG assertion

public class Test1 {

    /**
     * Example of counting names starting with 'A' using a traditional loop.
     */
    // @Test
    public void regular() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Abhishek");
        names.add("Dinesh");
        names.add("Ankur");
        names.add("Alex");
        names.add("Anshul");

        int count = 0;

        // Iterate through names and count ones starting with 'A'
        for (String actual : names) {
            if (actual.startsWith("A")) {
                count++;
            }
        }

        System.out.println("(1) Regular Count: " + count); // Expected: 4
    }

    /**
     * Example of filtering using Java Streams.
     */
    // @Test
    public void streamFilter() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Abhishek");
        names.add("Dinesh");
        names.add("Ankur");
        names.add("Bittu");
        names.add("Anshul");

        // Count names starting with 'A' using Stream API
        long count = names.stream()
                          .filter(s -> s.startsWith("A"))
                          .count();
        System.out.println("(2) Stream Count (A start): " + count);

        // Example using Stream.of()
        // NOTE: Original logic ignores startsWith result and always returns true
        long countFromStream = Stream.of("Abhishek", "Dinesh", "Ankur", "Bittu", "Anshul")
                                     .filter(s -> {
                                         s.startsWith("A"); // Evaluated but ignored
                                         return true;       // Always passes
                                     })
                                     .count();
        System.out.println("(3) Stream.of() Count (logic bug): " + countFromStream);

        // Example: Filter names longer than 4 characters and print only the first match
        names.stream()
             .filter(s -> s.length() > 4)
             .limit(1)
             .forEach(s -> System.out.println("(4) First Long Name: " + s)); // Expected: Abhishek
    }

    /**
     * Example of mapping, sorting, and combining streams.
     */
    // @Test
    public void streamMap() {
        ArrayList<String> names = new ArrayList<>();
        names.add("men");
        names.add("Dinesh");
        names.add("woman");

        // Filter names ending with 'a', convert to uppercase, and print
        Stream.of("Abhishek", "Dinesha", "Savita", "Bittu", "Anshul")
              .filter(s -> s.endsWith("a"))
              .map(String::toUpperCase)
              .forEach(s -> System.out.println("(5) Ends with 'a': " + s));

        // Sort names starting with 'A' and print in uppercase
        List<String> names1 = Arrays.asList("Abhishek", "Dinesh", "Ankur", "Bittu", "Anshul");
        names1.stream()
              .filter(s -> s.startsWith("A"))
              .sorted()
              .map(String::toUpperCase)
              .forEach(s -> System.out.println("(6) Sorted A-names: " + s));

        // Concatenate two streams
        Stream<String> combinedStream = Stream.concat(names.stream(), names1.stream());

        // Check if any name equals "Ankur" (case-insensitive)
        boolean flag = combinedStream.anyMatch(s -> s.equalsIgnoreCase("Ankur"));
        System.out.println("(7) Contains 'Ankur': " + flag);

        // Assert in TestNG
        Assert.assertTrue(flag);
    }

    /**
     * Example of collecting stream results into lists.
     */
    @Test
    public void streamCollect() {
        // Collect names ending with 'a' into a list after converting to uppercase
        List<String> resultList = Stream.of("Abhishek", "Dinesha", "Alekhya", "Bittu", "Anshul")
                                        .filter(s -> s.endsWith("a"))
                                        .map(String::toUpperCase)
                                        .collect(Collectors.toList());
        System.out.println("(8) First in 'Ends with a' list: " + resultList.get(0));

        // List with duplicates
        List<Integer> values = Arrays.asList(3, 2, 2, 7, 5, 1, 9, 7);

        // Print distinct integers
        System.out.println("(9) Distinct Integers:");
        values.stream()
              .distinct()
              .forEach(System.out::println);

        // Collect distinct integers in sorted order
        List<Integer> sortedDistinct = values.stream()
                                             .distinct()
                                             .sorted()
                                             .collect(Collectors.toList());
        System.out.println("(10) 3rd smallest unique value: " + sortedDistinct.get(2));
    }

    /**
     * Main method to run examples without a test framework.
     */
    public static void main(String[] args) {
        Test1 test = new Test1();
        test.regular();
        test.streamFilter();
        test.streamMap();
        test.streamCollect();
    }
}
