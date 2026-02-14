package org.vishal.practice.streams.employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GroupByDept {
    public static void main(String[] args) {
        List<Employee> list =
                Arrays.asList(
                        new Employee("001", "Emp1", "IT", 50000, "M"),
                        new Employee("002", "Emp2", "IT", 20000, "F"),
                        new Employee("003", "Emp3", "HR", 30000, "M"),
                        new Employee("004", "Emp4", "HR", 60000, "F"),
                        new Employee("005", "Emp5", "OP", 10000, "F"),
                        new Employee("006", "Emp6", "OP", 60000, "M"),
                        new Employee("007", "Emp7", "OP", 3000, "M"));

        Map<String, Optional<Employee>> result = list.stream()
                .collect(
                        Collectors.groupingBy(
                        Employee::getDept,
                        Collectors.maxBy(Comparator.comparingLong(Employee::getSalary))
                ));

        System.out.println("GroupedByDept - \n" + result);
    }
}