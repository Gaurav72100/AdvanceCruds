package com.example.AdvanceCruds.service;

import com.example.AdvanceCruds.Dao.EmployeeProjectDao;
import com.example.AdvanceCruds.model.Employee_Project;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class EmployeeProjectSevice {

    EmployeeProjectDao employeeProjectDao = new EmployeeProjectDao();

    // Asign project to employee
    public boolean asignProjectToEmployee(Employee_Project employeeProject) throws SQLException {

        //validation rule
        if(employeeProject.getRating()<1 || employeeProject.getRating()>6){
            throw  new IllegalArgumentException("Rating must be in the range between 1 and 5");
        }
       return employeeProjectDao.addEmployeeToProject(employeeProject);

    }
    
    // update Rating--
    public Employee_Project  updateRating(int employee_id,int project_id,int rating) throws SQLException {
        if(rating<1 || rating>6){
            throw  new IllegalArgumentException("Rating must be in between 1 to 5");
        }
       return employeeProjectDao.updateRatingOfEmp(employee_id,project_id,rating);
    }

    // Delete employee from project
    public boolean deleteEmployeeFromProject(int employee_id,int project_id) throws SQLException {
       return   employeeProjectDao.deleteEmployeeById(employee_id,project_id);

    }

    //Fetch all Project of an Employee
    public List<Integer> allProjectOfAEmployee(int employee_id) throws SQLException {
        List<Integer> projects= employeeProjectDao.getAllProjectOfEmployee(employee_id);
        return projects;
    }

    // Fetch all employee of a project
    public List<Integer> allEmployeeInAProject(int project_id) throws SQLException {
        List<Integer> employees = employeeProjectDao.getAllEmployee(project_id);
        return employees;
    }
}
