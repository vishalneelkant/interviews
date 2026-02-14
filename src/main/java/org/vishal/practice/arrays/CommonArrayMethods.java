package org.vishal.practice.arrays;

public class CommonArrayMethods {
    public static String arrayPrint(int[] array) {
        StringBuilder str = new StringBuilder();
        for(int i = 0; i < array.length; i++) {
            if(i == array.length - 1) {
                str.append(array[i]);
                continue;
            }
            str.append(array[ i ]).append(", ");
        }
        return str.toString();
    }
}
