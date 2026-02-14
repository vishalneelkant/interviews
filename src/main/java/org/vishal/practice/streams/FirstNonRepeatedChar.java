package org.vishal.practice.streams;

public class FirstNonRepeatedChar {

    public static void main(String[] args) {
        String s = "aaaJa Java articles are Awesome";
        char result = s.chars()
                .mapToObj(c-> (char) c)
                .filter(ch -> s.indexOf(ch) == s.lastIndexOf(ch))
                .findFirst()
                .orElse('0');

        System.out.println(result);
    }
}
