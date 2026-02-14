package org.vishal.practice.streams.person;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AverageAge {

    public static void main(String[] args) {
        List<Person> persons = Arrays.asList(
                new Person("Person2", 45),
                new Person("Person1", 18),
                new Person("Person1", 25),
                new Person("Person1", 12),
                new Person("Person1", 22)
        );

        getShortestAgeOfPerson(persons);
    }

    public static void getPersonsAvgAge2(List<Person> persons){
        Double averageAge = persons.stream()
                .collect(Collectors.averagingDouble(p ->  p.getAge()));
        System.out.println("Average age : " + averageAge);
    }

    public static void getLongestAgeOfPerson(List<Person> persons){
        Double longestAge = persons.stream()
                .collect(Collectors.maxBy(Comparator.comparing(person -> person.getAge()))).get().getAge();

        System.out.println("Longest Age in town is : " + longestAge);
    }

    public static void getShortestAgeOfPerson(List<Person> persons){
        Double shortestAgePerson = persons.stream()
                .collect(Collectors.minBy(Comparator.comparing(person -> person.getAge()))).get().getAge();

        System.out.println("shortest Age in town is : " + shortestAgePerson);
    }

    public static void getPersonsAvgAge(List<Person> persons){
        double averageAge = persons.stream()
                .collect(Collectors.averagingDouble(Person::getAge));

        System.out.println("Average age : " + averageAge);
    }
}
