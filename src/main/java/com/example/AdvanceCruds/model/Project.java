package com.example.AdvanceCruds.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@RequiredArgsConstructor
public class Project {

    private Integer id;
    private String name;
    private LocalDate start_date;
    private LocalDate end_date;
    private Integer budget;

    public Project(Integer id, String name, LocalDate start_date, LocalDate end_date, Integer budget) {
        this.id = id;
        this.name = name;
        this.start_date = start_date;
        this.end_date = end_date;
        this.budget = budget;
    }
}
