package org.vishal.practice.streams;

import java.util.Arrays;
import java.util.List;

public class PrimeNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,6,5,8,11,9,14,3,43);
        boolean isPrimeInList = numbers.stream()
                .anyMatch(PrimeNumber::isPrime);

        System.out.println("Is prime number present in list : " + isPrimeInList);

        if(isPrimeInList) {
            List<Integer> primeNumbers = numbers.stream()
                    .filter(PrimeNumber::isPrime)
                    .toList();

            System.out.println("prime numbers : " + primeNumbers);
        }
    }

    static boolean isPrime(Integer num) {
        if(num <= 1) {
            return false;
        }

        for(int i = 2; i<= num/2; i++) {
            if(num%i == 0) {
                return false;
            }
        }
        return true;
    }
}
