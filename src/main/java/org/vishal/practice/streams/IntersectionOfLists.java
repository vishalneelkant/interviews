package org.vishal.practice.streams;

import java.util.Arrays;
import java.util.List;

public class IntersectionOfLists {

    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(2,3,7,12,45,50);
        List<Integer> list2 = Arrays.asList(2,3,5,10,12,35,48);

        List<Integer> intersection = list1.stream()
                .filter(list2::contains)
                .toList();

        System.out.println("List 1 : " + list1);
        System.out.println("List 2 : " + list2);
        System.out.println("Intersection of both lists : " + intersection);
    }
}
