package org.vishal.practice.streams;

import java.util.Arrays;
import java.util.List;

public class RemoveDuplicates {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4,12,5,6,4,2,6,4,8,12,5,6,5,11);

        List<Integer> uniquelist = list.stream()
                .distinct()
                .toList();
        System.out.println("List with duplicates : " + list);
        System.out.println("List without duplicates : " + uniquelist);
    }
}
