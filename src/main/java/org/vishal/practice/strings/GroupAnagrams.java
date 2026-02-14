package org.vishal.practice.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupAnagrams {

    public final static int MAX_CHAR = 26;

    public static void main(String[] args) {
        String[] arr = { "act", "god", "cat", "dog", "tac" };

        ArrayList<ArrayList<String>> res = anagrams(arr);

        for (List<String> group : res) {
            for (String word : group) {
                System.out.print(word + " ");
            }
            System.out.println();
        }

        Map<String, List<String>> resMap = Arrays.stream(arr)
                .collect(Collectors.groupingBy(GroupAnagrams::getKey));

        System.out.println(resMap);
    }

    private static ArrayList<ArrayList<String>> anagrams(String[] arr) {
        ArrayList<ArrayList<String>> result = new ArrayList<>();
        HashMap<String, Integer> freqMap = new HashMap<>();

        for (String str : arr) {
            String key = getHash(str);
            if (!freqMap.containsKey(key)) {
                freqMap.put(key, result.size());
                result.add(new ArrayList<>());
            }

            result.get(freqMap.get(key)).add(str);
        }
        return result;
    }

    private static String getHash(String str) {
        StringBuilder hash = new StringBuilder();
        int[] freq = new int[ MAX_CHAR ];

        for (char ch : str.toCharArray()) {
            freq[ ch - 'a' ]++;
        }

        for (int i = 0; i < MAX_CHAR; i++) {
            hash.append(freq[ i ]);
            hash.append('@');
        }

        return hash.toString();
    }

    private static String getKey(String str) {
        char[] charArray = str.toCharArray();
        Arrays.sort(charArray);
        return new String(charArray);
    }

}
