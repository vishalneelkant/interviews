package org.vishal.practice.streams;

import java.util.HashSet;
import java.util.Set;

public class FirstRepeatingChar {

    public static void main(String[] args) {
        String s = "Java articles are Awesome";
        Set<Character> unique = new HashSet<>();
        char result = s.chars()
                .mapToObj(c ->(char) c)
                .filter(ch -> !unique.add(ch))
                .findFirst()
                .orElse('0');

        System.out.println("First repeating char = " + result);
    }
}
