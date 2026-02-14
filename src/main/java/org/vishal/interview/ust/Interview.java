package org.vishal.interview.ust;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Interview {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,2,3,4,4,6,7,8,8,8,8,8);
        Set<Integer> freq = new HashSet<>();

        List<Integer> duplicates = numbers.stream()
                .filter(num -> !freq.add(num))
                .distinct()
                .toList();

        System.out.println(duplicates);
    }
}
