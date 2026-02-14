package org.vishal.interview.ey;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class Interview_L1_Q2 {

    public static void main(String[] args) {
        int[] arr = {50,70,20,10};
        Optional<Integer> secondHighest = Arrays.stream(arr)
                .boxed()
                .sorted(Comparator.comparingInt(num -> (int)num).reversed())
                .skip(1)
                .findFirst();
        secondHighest.ifPresent(System.out::println);
    }
}
