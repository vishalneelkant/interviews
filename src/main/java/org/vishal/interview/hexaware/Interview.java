package org.vishal.interview.hexaware;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Interview {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(1,2,3,4,5,2,6,2,7,4,3,4,3,7,5,3,5,7);
        num.stream()
                .filter(n -> n % 2 != 0 )
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )).entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(System.out::println);
    }
}
