package org.vishal.interview.ey;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Interview_L2_Q1 {
    public static void main(String[] args) {
        String s = "spring boot spring microservice spring java microservice java";
        List<Map.Entry<String, Long>> freq = Arrays.stream(s.split(" ")).
        collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        )).entrySet().stream()
        .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
        .limit(3).toList();

        System.out.println(freq);
    }
}
