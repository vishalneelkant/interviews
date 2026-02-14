package org.vishal.practice.strings;

import java.util.Arrays;
import java.util.List;

public class CharFreqInListOfStrings {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("listen", "silent", "hello",
                "world", "night", "thing");
        char target = 'g';

        System.out.println("Freq of " + target + " = " + getCharFreq2(words, target));
    }

    private static long getCharFreq(List<String> words, char target) {
        return words.stream()
                .flatMapToInt(CharSequence::chars)
                .filter(ch -> ch == target)
                .count();

    }


    private static long getCharFreq2(List<String> words, char target){
        return words.stream()
                .flatMapToInt(i -> i.chars())
                .mapToObj(i -> (char) i)
                .filter(i -> i==target)
                .count();

    }

}
