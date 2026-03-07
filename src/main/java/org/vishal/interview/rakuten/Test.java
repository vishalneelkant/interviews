package org.vishal.interview.rakuten;



import java.util.*;

public class Test {
    public static void main(String[] args) {
        //words = ["eat", "tea", "tan", "ate", "nat", "bat"]
        /*
        	    ["eat", "tea", "ate"],
	            ["tan", "nat"],
	            ["bat"]
         */
        List<String> words = List.of("eat", "tea", "tan", "ate", "nat", "bat");

        Map<String, List<String>> map = new HashMap<>();

        for(String word : words){

            char[] charArray = word.toCharArray();
            Arrays.sort(charArray);

            String key = new String(charArray);

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(word);
        }

        System.out.println(map.values());

    }

}

