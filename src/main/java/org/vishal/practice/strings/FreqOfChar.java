package org.vishal.practice.strings;

public class FreqOfChar {

    public static void main(String[] args) {
        String s = "aaabbcccdddd";
        char ch = 'd';

        System.out.println("Freq of " + ch + " = " + getFreq(s, ch));
    }

    private static int getFreq(String s, char ch) {
        long freq = s.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> c.equals(ch))
                .count();
        return Math.toIntExact(freq);
    }
}
