package com.example.AdvanceCruds.model;


import lombok.Data;

import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;

@Data
public class Employee {

    private Integer id;
    private String name;
    private String email;
    private String department;
    private Integer salary;
    private LocalDate date_of_joining;

    public Employee(Integer id, String name, String email, String department, Integer salary, LocalDate date_of_joining) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.date_of_joining = date_of_joining;
    }

    public Employee() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(id, employee.id) && Objects.equals(name, employee.name) && Objects.equals(email, employee.email) && Objects.equals(department, employee.department) && Objects.equals(salary, employee.salary) && Objects.equals(date_of_joining, employee.date_of_joining);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, department, salary, date_of_joining);
    }
}
