package org.vishal.interview.coforge;

import java.util.HashMap;
import java.util.Map;

public class Interview {

    public static void main(String[] args) {
        //Given a string s, return length of longest substring without repeating characters.
        //Input: abcabcbb

        String s = "abcababdcefcbb";
        int maxLength = 0;
        Map<Character, Integer> lastSeenIndexMap = new HashMap<>();
        for(int beg = 0, end = 0; end < s.length(); end++) {
            char currChar = s.charAt(end);
            if(lastSeenIndexMap.containsKey(currChar)) {
                beg = Math.max(lastSeenIndexMap.get(currChar) + 1, beg);
            }
            lastSeenIndexMap.put(currChar, end);
            maxLength = Math.max(maxLength, end - beg + 1);
        }
        System.out.println("Longest substring length = " + maxLength);
    }
}
