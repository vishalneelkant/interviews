package org.vishal.practice.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class MergeSortedLists {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(3,7,12,45,50);
        List<Integer> list2 = Arrays.asList(2,3,5,10,12,35,48);

        List<Integer> mergedSortedList = Stream.concat(list1.stream(), list2.stream())
                .sorted()
                .toList();

        System.out.println("List 1 : " + list1);
        System.out.println("List 2 : " + list2);
        System.out.println("MergedList : " + mergedSortedList);
    }
}
