package org.vishal.interview.accolite;

import java.util.List;

public class Accolite {

    public static void main(String[] args) {
        /*
        Remove adjacent same characters from given string
        string1 : acaaabbdddac
        output acac

        string2 : axxyczzdddc
        output ay
         */

        String s1 = "acaaabbdddac";
        List<Character> result = s1.chars()
                .mapToObj(c-> (char) c)
                .filter(ch -> s1.indexOf(ch) == s1.lastIndexOf(ch))
                .toList();
        System.out.println(result);
    }
}
