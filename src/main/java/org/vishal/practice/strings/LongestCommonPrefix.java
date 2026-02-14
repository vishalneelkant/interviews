package org.vishal.practice.strings;

import java.util.Arrays;
import java.util.List;

public class LongestCommonPrefix {

    public static void main(String[] args) {
        List<String> strings = Arrays.asList("flower", "iflow", "flight");
        System.out.println("Longest common prefix = " + getCommonPrefix(strings));
    }

    private static String getCommonPrefix(List<String> strings) {
        return strings.stream()
                .reduce( (s1,s2) -> {
                    int length = Math.min(s1.length(), s2.length());
                    int i = 0;
                    while(i < length && s1.charAt(i) == s2.charAt(i)) {
                        i++;
                    }
                    return s1.substring(0,i);
                }).orElse("");
    }
}
