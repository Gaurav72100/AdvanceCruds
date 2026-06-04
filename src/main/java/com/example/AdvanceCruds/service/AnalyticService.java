package com.example.AdvanceCruds.service;

import com.example.AdvanceCruds.model.Employee;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalyticService {

    // Group employee based on department
    public Map<String, List<Employee>> getAllEmpSameDept(List<Employee> employee){
        return  employee.stream().collect(Collectors.groupingBy(Employee::getDepartment));
    }

    // filter salary on given amount
    public List<Employee> filerEmployee(List<Employee> employee , int amount){
        return employee.stream().filter(n->n.getSalary()>amount).collect(Collectors.toList());
    }

    //Average Salary per department
    public Map<String,Double> avgSalaryPerDepartment(List<Employee> employees){
        return  employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)));
    }
    // a)sorted by salary
    public List<Employee> sortedSalaryEmp(List<Employee> employees){
        return  employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }
    //b) sorted by date of joining
    public List<Employee> sortedByDateOfJoining(List<Employee> employees){
        return  employees.stream().sorted(Comparator.comparing(Employee::getDate_of_joining))
                .collect(Collectors.toList());
    }

    // sort employee by department then by salary
    public List<Employee> sortByDeptAndSalary(List<Employee> employees){
        return employees.stream().sorted(Comparator.comparing(Employee::getDepartment))
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }



}
