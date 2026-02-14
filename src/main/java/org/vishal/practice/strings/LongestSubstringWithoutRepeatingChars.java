package org.vishal.practice.strings;

import java.util.HashMap;

public class LongestSubstringWithoutRepeatingChars {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println("The length of the longest substring without repeating characters is: " + lengthOfLongestSubstring(s));
    }

    private static int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxLength = 0;
        HashMap<Character, Integer> lastSeenIndexMap = new HashMap<>();

        for(int start = 0, end = 0; end < n; end++) {
            char currentChar = s.charAt(end);
            if(lastSeenIndexMap.containsKey(currentChar)) {
                start = Math.max(lastSeenIndexMap.get(currentChar) + 1, start);
            }
            lastSeenIndexMap.put(currentChar, end);
            maxLength = Math.max(maxLength, end - start + 1);
        }
        return maxLength;
    }
}
