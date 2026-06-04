package com.example.AdvanceCruds.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@RequiredArgsConstructor
public class Employee_Project {

    private int employee_id;
    private int project_id;
    private LocalDate assigned_date;
    private String role;
    private int rating;

    public Employee_Project(int employee_id, int project_id, LocalDate assigned_date, String role, int rating) {
        this.employee_id = employee_id;
        this.project_id = project_id;
        this.assigned_date = assigned_date;
        this.role = role;
        this.rating = rating;
    }
}
