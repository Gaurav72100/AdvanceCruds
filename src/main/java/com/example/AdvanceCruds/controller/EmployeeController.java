package com.example.AdvanceCruds.controller;


import com.example.AdvanceCruds.model.Employee;
import com.example.AdvanceCruds.service.EmployeeService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

    EmployeeService employeeService = new EmployeeService();

    //For Creating
    @PostMapping("/create")
    public ResponseEntity<String> createdEmployee(@RequestBody Employee employee) throws SQLException {
       boolean flag= employeeService.createEmployee(employee);
       if(flag){
           return  ResponseEntity.ok("Created Successfully");
       }
       else{
           return ResponseEntity.ok("Not Created");
       }
    }

    //For delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletedEmployee(@PathVariable int id) throws SQLException {
       boolean flag= employeeService.deleteByid(id);
       if (flag){
           return ResponseEntity.ok("Deleted Successfully");
       }
       else{
           return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("Data Not Found");
       }
    }
    //Get by id
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) throws SQLException {
      Employee employee =  employeeService.getById(id);
        return  new ResponseEntity<>(employee,HttpStatus.OK);

    }
    //Get All Employee in the database
    @GetMapping("/all")
    public ResponseEntity<List<Employee>> getAllEmployee() throws SQLException {
        List<Employee> employees = employeeService.getAllEmployee();
        return  new ResponseEntity<>(employees,HttpStatus.OK);
    }

    //To update
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateData(@PathVariable int id ,@RequestParam int salary,@RequestParam String department) throws SQLException {
        Employee employee= employeeService.updateEmployeeData(id, salary, department);
        return  new ResponseEntity<>(employee,HttpStatus.OK);
    }
    //download csv file of database
    @GetMapping("/downloadcsv")
    public void downloadCsv(HttpServletResponse response) throws SQLException, IOException {
        List<Employee> employees =employeeService.getAllEmployee();
        //createCsv(employees);
        PrintWriter printWriter = response.getWriter();
        printWriter.println("id,name,email,department,salary,date_of_joining");
        for (Employee emp :employees){
            printWriter.println(emp.getId()+","+emp.getName()+","+emp.getEmail()+","+ emp.getDepartment()+","+emp.getSalary()+","+emp.getDate_of_joining());
        }
        printWriter.flush();
    }


    @GetMapping("/export")
    public ResponseEntity<InputStreamResource> exportEmployees() throws IOException, SQLException {

        ByteArrayInputStream excelFile = employeeService.genetrateExcel();

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=employees.xlsx");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(excelFile));
    }


}
