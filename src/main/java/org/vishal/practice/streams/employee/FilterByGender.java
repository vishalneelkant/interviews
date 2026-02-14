package org.vishal.practice.streams.employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FilterByGender {

    public static void main(String[] args) {
        List<Employee> list =
                Arrays.asList(
                        new Employee("001", "Emp1", "IT", 50000L, "M"),
                        new Employee("002", "Emp2", "IT", 20000L, "F"),
                        new Employee("003", "Emp3", "HR", 30000L, "M"),
                        new Employee("004", "Emp4", "HR", 60000L, "F"),
                        new Employee("005", "Emp5", "OP", 10000L, "F"),
                        new Employee("006", "Emp6", "OP", 60000L, "M"),
                        new Employee("007", "Emp7", "OP", 3000L, "M"));

        Map<Boolean, List<Employee>> partitionByGender = list.stream()
                .collect(Collectors.partitioningBy(employee -> employee.getGender().equals("F")));

        List<Employee> femaleEmployees = partitionByGender.get(true);
        List<Employee> maleEmployees = partitionByGender.get(false);

        System.out.println("Gender wise partitioning - \nFemale employees : \n" + femaleEmployees + "\nMale employees - \n" + maleEmployees);

        Double avgFemaleSalary = femaleEmployees.stream()
                .collect(Collectors.averagingLong(Employee::getSalary));

        System.out.println("Average female salary = " + avgFemaleSalary);

        Double avgMaleSalary = maleEmployees.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println("Average male salary = " + avgMaleSalary);


    }
}
