package org.vishal.interview.accolite;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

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

        System.out.println("result: "+ removeAdjacentSameCharacter(s1));
    }

    public static String removeAdjacentSameCharacter(String input){

            char[] inputArray = input.toCharArray();
            int j = 0;
            int i = 1;

            while(i < inputArray.length) {
                if(inputArray[i-1]==inputArray[i]){
                    j = i-1;
                    while(i < inputArray.length && inputArray[j]==inputArray[i]){
                        inputArray[i] = '#';
                        i++;
                    }
                    inputArray[j] = '#';
                }
                i++;
            }
            StringBuilder result = new StringBuilder();

            for (char c : inputArray) {
                if (c != '#') {
                    result.append(c);
                }
            }

            return result.toString();
    }
}
