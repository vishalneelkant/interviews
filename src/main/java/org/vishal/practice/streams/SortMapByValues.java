package org.vishal.practice.streams;

import java.util.Map;

public class SortMapByValues {

    public static void main(String[] args) {
        Map<String, Integer> map = Map.of("apple", 1, "banana", 3, "kiwi", 2, "watermelon", 4);
        map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(2)
                .forEach(System.out::println);
    }
}
