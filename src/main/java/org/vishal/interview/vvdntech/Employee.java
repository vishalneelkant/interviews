package org.vishal.interview.vvdntech;

public class Employee {

    private String id;

    private String name;

    private String deptId;

    public Employee(String id, String name, String deptId) {
        this.id = id;
        this.name = name;
        this.deptId = deptId;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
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
}
