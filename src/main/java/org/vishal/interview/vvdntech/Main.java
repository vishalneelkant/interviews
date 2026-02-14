package org.vishal.interview.vvdntech;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
                new Employee("001", "Emp1", "11"),
                new Employee("002", "Emp2", "11"),
                new Employee("003", "Emp3", "22"));
        Map<String, String> dept = new HashMap<>();
        dept.put("001", "Dept1");
        dept.put("002", "Dept1");
        dept.put("003", "Dept2");

        Map<String, String> result = list.stream()
                .collect(Collectors.toMap(
                        Employee::getId,
                        employee -> dept.get(employee.getId())
                ));

        System.out.println(result);
    }
}