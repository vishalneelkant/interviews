package org.vishal.interview.airtel;

import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        String str = "abcddeffgg";
        String expect = "abcdefg";

        //System.out.println(getNonRepeatingStr(str));
        Set<Character> set = new HashSet<>();


        String word = str.chars()
                 .mapToObj(i -> (char) i).filter(set::add)
                .map(String::valueOf)
                .reduce("", (a, b) -> a+b);

        String word2 = str.chars().distinct().mapToObj(i -> String.valueOf((char) i))
                    .collect(Collectors.joining());
        System.out.println(word2);

    }

    public static String getNonRepeatingStr(String str){
        Set<Character> set = new HashSet<>(); //abcdefg
        StringBuilder sb = new StringBuilder(); //abcdefg

        for(int i=0; i<str.length(); i++){ //g
            char ch = str.charAt(i);
            if(set.contains(ch)){
                continue;
            }
            sb.append(ch);
            set.add(ch);
        }

        return sb.toString();

    }
}

