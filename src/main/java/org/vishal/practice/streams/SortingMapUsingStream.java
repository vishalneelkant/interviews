package org.vishal.practice.streams;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class SortingMapUsingStream {

    public static void main(String[] args) {
        String  str = "asasacsdascdsas";

        Map<Character, Long> freqMapSortedByValues = str.chars().mapToObj(i -> (char) i)
                .collect(Collectors.groupingBy(
                        i -> i,
                        HashMap::new,
                        Collectors.counting()
                )).entrySet().stream().sorted(Map.Entry.<Character, Long> comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        Map<Character, Long> freqMap = str.chars().mapToObj(i -> (char) i)
                .collect(Collectors.groupingBy(
                        i -> i,
                        HashMap::new,
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Character, Long> comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        System.out.println(freqMap);
    }
}
