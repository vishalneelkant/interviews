package org.vishal.practice.streams.employee;

public class Employee {

    private String id;

    private String name;

    private String dept;

    private long salary;

    private String gender;

    public Employee(String id, String name, String dept, long salary, String gender) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.gender = gender;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public long getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "\n[empId=" + id + "\nempDept=" + dept + "\nempGender=" + gender + "\nempSalary=" + salary + "]\n";
    }
}
