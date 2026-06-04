package com.example.AdvanceCruds.controller;

import com.example.AdvanceCruds.model.Employee;
import com.example.AdvanceCruds.model.Employee_Project;
import com.example.AdvanceCruds.service.EmployeeProjectSevice;
import com.example.AdvanceCruds.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/empProject")
public class EmployeeProjectController {

    EmployeeProjectSevice employeeProjectSevice = new EmployeeProjectSevice();

    // Assign Project to an employee
    @PostMapping("/created")
    public ResponseEntity<String> assignProjectToEmployee(@RequestBody Employee_Project employeeProject) throws SQLException {
      boolean flag=  employeeProjectSevice.asignProjectToEmployee(employeeProject);
        if (flag){
            return ResponseEntity.ok("Created Sucessfully");
        }
        else{
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Created");
        }
    }


    // updated rating
    @PutMapping("/{empId}")
    public ResponseEntity<Employee_Project> updateRating(@PathVariable int empId,@RequestParam int project_id,@RequestParam int rating) throws SQLException {
       Employee_Project employeeProject= employeeProjectSevice.updateRating(empId, project_id, rating);
       return new ResponseEntity<>(employeeProject,HttpStatus.OK);
    }

    // Delete Employee From Project
    @DeleteMapping("/{eId}")
      public ResponseEntity<String> deleteEmployeeFromProject(@PathVariable int eId,@RequestParam int project_id) throws SQLException {
        boolean flag = employeeProjectSevice.deleteEmployeeFromProject(eId, project_id);
        if(flag){
            return ResponseEntity.ok("Deleted SuccessFully");
        }
        else{
            return ResponseEntity.ok("Not Found And Not Deleted");
        }
      }

     //Get All Project of an Employee
    @GetMapping("/project/{eId}")
    public ResponseEntity<List<Integer>> getAllProjectOfAnEmployee(@PathVariable int eId) throws SQLException {
        List<Integer> project = employeeProjectSevice.allProjectOfAEmployee(eId);
        if(project.isEmpty()){
            return  ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(project);
    }

    // Fetch employee of a project
    @GetMapping("/employee/{pId}")
    public ResponseEntity<List<Integer>> getAllEmployeeOfAProject(@PathVariable int pId) throws SQLException {
        List<Integer> employees = employeeProjectSevice.allEmployeeInAProject(pId);
        if(employees.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(employees);
    }



}
