package org.vishal.practice.streams;

import java.util.Arrays;
import java.util.List;

public class NumbersStartingWith1 {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,32,43,113,191,20,10);

        List<Integer> result = nums.stream()
                .map(String::valueOf)
                .filter(s -> s.startsWith("1"))
                .map(Integer::valueOf)
                .toList();

        System.out.println("Numbers starting with 1 : " + result);
    }
}
