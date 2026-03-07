package org.vishal.interview.teradata;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Anagram {
    public static void main(String[] args) {
        String str1 = "Letters";
        String str2 = "Lettres";

        System.out.println(isAnagramWithFreqMap(str1,str2));
    }

    public static boolean isAnagramWithFreqMap(String str1, String str2){
        if(str1.length()!=str2.length()){
            return false;
        }

        Map<Character, Integer> freqMap = new HashMap<>();

        for(char ch : str1.toCharArray()){
            freqMap.put(ch, freqMap.getOrDefault(ch, 0)+1);
        }

        for(char ch : str2.toCharArray()){
            if(freqMap.get(ch)==null){
                return false;
            }
            else if(freqMap.get(ch)>1){
                freqMap.put(ch, freqMap.get(ch)-1);
            }
            else{
                freqMap.remove(ch);
            }
        }

        return freqMap.isEmpty();
    }

    public static boolean isAnagramWithSorting(String str1, String str2){
        char[] str1Array = str1.toCharArray();
        char[] str2Array = str2.toCharArray();

        Arrays.sort(str1Array);
        Arrays.sort(str2Array);

        return Arrays.equals(str1Array, str2Array);

    }
}
