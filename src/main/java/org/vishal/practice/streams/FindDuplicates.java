package org.vishal.practice.streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicates {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4,12,5,6,4,2,6,4,8,12,5,6,5,11);
        Set<Integer> set = new HashSet<>();
        List<Integer> duplicates = list.stream()
                .filter(n -> !set.add(n))
                .distinct()
                .toList();

        System.out.println("Duplicates : " + duplicates);
    }
}
