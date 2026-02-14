package org.vishal.interview.virtusa;

public class Interview {
    public static void main(String[] args) {
        int[] numbers = {5,0,2,0,0,3,4};
        int i = 0;
        int nonZeroPointer = 0;
        while(i < numbers.length - 1) {
            if(numbers[i] != 0) {
                
            }
            else {
                nonZeroPointer = i;
            }
            i++;
        }

        for(int j = 0; j< numbers.length; j++) {
            System.out.println(numbers[j]);
        }
    }
}
