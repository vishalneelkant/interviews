package org.vishal.practice.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFreqElements {

    public static void main(String[] args) {
        int k = 4;
        int[] array1 = {1,1,1,2,2,4,5,5,6,6,6};
        System.out.println("Top " + k + " frequent elements in " + CommonArrayMethods.arrayPrint(array1) + " = " + topKFreqElements(k, array1));
    }

    private static String topKFreqElements(int k, int[] array) {
        List<Integer> res = new ArrayList<>();
        if(k <= 0) {
            return res.toString();
        }
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : array) {
            if (freqMap.containsKey(num)) {
                freqMap.put(num, freqMap.get(num) + 1);
            }
            else {
                freqMap.put(num, 1);
            }
        }

        for(int i : array) {
            if (freqMap.get(i) >= k && !res.contains(i)) {
                res.add(i);
            }
        }

        return res.toString();
    }
}
