package org.vishal.interview.tcs;

import java.util.Arrays;

public class FreqOfWord {

    public static void main(String[] args) {
        String[] arr = {"java code", "java ruby java"};
        for(int i = 0; i < arr.length; i++) {
            long count =
                    Arrays.stream(arr[ i ].toLowerCase().split("\\s+"))
                            .filter(word -> word.equals("java"))
                            .count();
            System.out.println("Java occurs " + count + " times in string at index " + i);
        }

    }
}
