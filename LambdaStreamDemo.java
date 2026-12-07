package com.assignmenttwo.demo;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class LambdaStreamDemo {
    public static void run() {
        List<Integer> marks = Arrays.asList(78, 92, 65, 92, 84, 55, 78, 99);

        Function<Integer, Integer> square = number -> number * number;
        System.out.println("Square of 6 using Function: " + square.apply(6));

        System.out.println("\nOriginal marks:");
        marks.forEach(mark -> System.out.print(mark + " "));
        System.out.println();

        System.out.println("Passed marks (filter):");
        marks.stream()
                .filter(mark -> mark >= 70)
                .forEach(System.out::println);

        System.out.println("Marks increased by 5 (map):");
        marks.stream()
                .map(mark -> mark + 5)
                .forEach(System.out::println);

        System.out.println("Sorted marks:");
        marks.stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println("Distinct marks:");
        marks.stream()
                .distinct()
                .forEach(System.out::println);

        System.out.println("First 3 marks (limit):");
        marks.stream()
                .limit(3)
                .forEach(System.out::println);

        System.out.println("Skipping first 2 marks (skip):");
        marks.stream()
                .skip(2)
                .forEach(System.out::println);

        System.out.println("Method reference example:");
        marks.stream()
                .filter(mark -> mark >= 90)
                .forEach(System.out::println);
    }
}
