package org.vishal.practice.streams;

import java.util.Arrays;

public class KthSmallestElement {
    public static void main(String[] args) {
        int[] array = {1,2,3,1,6,11,0,8};
        int k = 5;
        
        int kthSmallest = Arrays.stream(array)
                .distinct()
                .sorted()
                .skip(k-1)
                .findFirst()
                .orElse(-1);

        System.out.println("In array : " + Arrays.toString(array) + " " + k +"th smallest element : " + kthSmallest);
    }
}
