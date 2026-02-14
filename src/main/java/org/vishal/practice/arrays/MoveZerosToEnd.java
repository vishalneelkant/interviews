package org.vishal.practice.arrays;

import static org.vishal.practice.arrays.CommonArrayMethods.arrayPrint;

public class MoveZerosToEnd {

    public static void main(String[] args) {
        int[] arr1 = {7,0,6,4,0,1,0,8,0};
        int[] arr2 = {1,5,0,4,0,7,9,8,4};
        System.out.println("Before - " + arrayPrint(arr1) + "\nAfter moving zeroes to the end - " + arrayPrint( moveAllZeroesToTheEndUsingTempArray(arr1)));
        System.out.println("Before - " + arrayPrint(arr1) + "\nAfter moving zeroes to the end - " + arrayPrint( moveAllZeroesToTheEndUsingSameArray(arr1)));
        System.out.println("Before - " + arrayPrint(arr2) + "\nAfter moving zeroes to the end - " + arrayPrint( moveAllZeroesToTheEndUsingTempArray(arr2)));
        System.out.println("Before - " + arrayPrint(arr2) + "\nAfter moving zeroes to the end - " + arrayPrint( moveAllZeroesToTheEndUsingSameArray(arr2)));
    }

    private static int[] moveAllZeroesToTheEndUsingSameArray(int[] array) {
        int len = array.length;
        int nonZeroIndex = 0;
        for(int i = 0; i < len; i++) {
            if(array[i] != 0) {
                int temp = array[i];
                array[i] = array[nonZeroIndex];
                array[nonZeroIndex] = temp;
                nonZeroIndex++;
            }
        }
        return array;
    }

    private static int[] moveAllZeroesToTheEndUsingTempArray(int[] array) {
        int[] temp = new int[array.length];
        int nonZeroIndex = 0;

        for (int j : array) {
            if (j != 0) {
                temp[ nonZeroIndex ] = j;
                nonZeroIndex++;
            }
        }
        return temp;
    }
}
