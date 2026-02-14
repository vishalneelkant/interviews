package org.vishal.interview.capgemini;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Interview {

    public static void main(String[] args) {
        String s1 = new String("java");
        String s2 = "java";

        System.out.println(s1.equals(s2));
        System.out.println(s1 == s2);

        int a = 100;
        int b = 100;
        int c = 101;
        int d = 101;

        System.out.println(a==b);
        System.out.println(c==d);

        Stream<Integer> s = Stream.of(1,2,3);
        s.forEach(System.out::print);
        //s.forEach(System.out::print); //exception - Exception in thread "main" java.lang.IllegalStateException: stream has already been operated upon or closed
        System.out.println();

        String input = "HelloWorld";

        Map<Character, Integer> freqMap = new HashMap<>();

        for(int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if(freqMap.containsKey(ch)) {
                freqMap.put(ch, freqMap.get(ch) + 1);
            }
            else {
                freqMap.put(ch, 1);
            }
        }

        System.out.println(freqMap);

        Map<Character, Long> result = input.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println(result);
    }
}
