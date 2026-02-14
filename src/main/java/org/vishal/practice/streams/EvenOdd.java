package org.vishal.practice.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenOdd {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        Map<Boolean, List<Integer>> partitionedMap = list.stream()
                .collect(Collectors.partitioningBy(n-> n%2 == 0));

        List<Integer> even = partitionedMap.get(true);
        List<Integer> odd = partitionedMap.get(false);

        System.out.println("Even nums : " + even);
        System.out.println("Odd nums : " + odd);

        System.out.println("Sum of even numbers = " + (Integer) even.stream().mapToInt(n -> n).sum());
        System.out.println("Sum of odd numbers = " + (Integer) odd.stream().mapToInt(n -> n).sum());

    }
}
