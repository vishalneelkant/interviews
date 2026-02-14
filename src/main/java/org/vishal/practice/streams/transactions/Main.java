package org.vishal.practice.streams.transactions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("2022-01-01", 100),
                new Transaction("2022-01-01", 200),
                new Transaction("2022-01-02", 300),
                new Transaction("2022-01-02", 400),
                new Transaction("2022-01-03", 500),
                new Transaction("2022-01-04", 600)
        );

        getTotalTransactionEachDay(transactions);

    }

    public static void getTotalTransactionEachDay(List<Transaction> transactions){

        Map<String, Integer> totalTransactionEachDay = transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getDate,
                        TreeMap::new,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Transaction::getAmount)),
                                optional -> optional.map(Transaction::getAmount).orElse(0)
                        )
                ));

        System.out.println("Transactions data : " + totalTransactionEachDay);
    }

    public static void getHighestTransactionEachDay(List<Transaction> transactions){

        Map<String, Transaction> highestTransactionEachDay = transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getDate,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(t -> t.getAmount())),
                                Optional::get
                        )
                ));

        System.out.println("Transactions data : " + highestTransactionEachDay);
    }

    public static void getTransactionEachDay(List<Transaction> transactions){
        Map<String, Integer> transactionsEachDay = transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getDate,
                        Collectors.summingInt(Transaction::getAmount)
                ));

        System.out.println("Transactions data : " + transactions);

        System.out.println("Sum of transaction amounts for each day : " + transactionsEachDay);
    }
}
