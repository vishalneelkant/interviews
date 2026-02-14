package org.vishal.interview.ey;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PracticeQues1 {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);

        Map<List<Integer>, Double> result = getResult(list, 2);

        System.out.println(result);
    }

    private static Map<List<Integer>, Double> getResult(List<Integer> list, int breakIntoSmallerArrays) {
        Map<List<Integer>, Double> result = new HashMap<>();
        if(breakIntoSmallerArrays > list.size()) {
            return result;
        }
        // if breakIntoSmallerArrays = 2, list.size = 10 --> size of smaller arrays = 5
        int sizeOfEachSmallArray = list.size() / breakIntoSmallerArrays;
        boolean unevenListDistribution = false;
        if(sizeOfEachSmallArray * breakIntoSmallerArrays != list.size()) {
            //one of the lists will have to be shorter
            unevenListDistribution = true;
            sizeOfEachSmallArray++;
        }
        int j = 0;
        while(j < list.size()) {
            List<Integer> smallerList = new ArrayList<>();
            int i = sizeOfEachSmallArray;
            while (i > 0) {
                smallerList.add(list.get(j++));
                i--;
                if(unevenListDistribution && j == list.size()) {
                    break;
                }
            }
            result.put(smallerList, getAverage(smallerList));
        }
        return result;
    }

    private static Double getAverage(List<Integer> smallerList) {
        return smallerList.stream()
                .collect(Collectors.averagingDouble(num -> num));
    }
}
