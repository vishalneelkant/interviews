package org.vishal.interview.ey;

import java.util.Arrays;
import java.util.List;

public class PracticeQues2 {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        int evenSum = list.stream()
                .filter(num -> num % 2 == 0)
                .mapToInt(num -> num)
                .sum();
        List<Integer> even = list.stream()
                .filter(num -> num%2 == 0 )
                .toList();
        System.out.println("List : " + even + " \nSum : " + evenSum);
    }
}
