package com.example.AdvanceCruds.service;

import com.example.AdvanceCruds.Dao.EmployeeDao;
import com.example.AdvanceCruds.model.Employee;
import com.example.AdvanceCruds.model.Project;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;
import java.util.regex.Pattern;

@Service
public class EmployeeService {

    EmployeeDao  employeeDao = new EmployeeDao();
    //Validation email
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    //For Creating
    public boolean createEmployee(Employee employee) throws SQLException {

        if (!EMAIL_PATTERN.matcher(employee.getEmail()).matches()) {
            throw new IllegalArgumentException("Invalid email format: " + employee.getEmail());
        }
        if(employeeDao.isEmailExist(employee.getEmail())) {
            throw new IllegalArgumentException("Email already in use: " + employee.getEmail());
        }
        if(employee.getSalary() < 0){
            throw new IllegalArgumentException("Salary must be greater than 0");
        }
        return employeeDao.addEmployee(employee);
    }

    //Fetch by id
    public Employee getById(int id) throws SQLException {
       Optional<Employee> employee  = employeeDao.getEmployeeById(id);
       return employee.get();
    }

    //Get All Employee
    public List<Employee> getAllEmployee() throws SQLException {
        return  employeeDao.getAllEmployee();
    }

   // delete by id
    public boolean deleteByid(int id) throws SQLException {
      return employeeDao.deleteById(id);
    }

    //update data of employee
    public Employee updateEmployeeData(int id,int salary,String department) throws SQLException {
        Employee updated= employeeDao.UpdateSalaryAndDepartment(id,salary,department);
       return  updated;
    }

   // upload csv file of json data
    public ByteArrayInputStream genetrateExcel() throws SQLException, IOException {

        XSSFWorkbook workbook = new XSSFWorkbook();

        // Create a sheet
        XSSFSheet sheet = workbook.createSheet("Employees Details");
        List<Employee> employees = new ArrayList<>(employeeDao.getAllEmployee());
        int rowNum = 0;

        // Header Row
        Row header = sheet.createRow(rowNum++);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("NAME");
        header.createCell(2).setCellValue("EMAIL");
        header.createCell(3).setCellValue("DEPARTMENT");
        header.createCell(4).setCellValue("SALARY");
        header.createCell(5).setCellValue("DATEOFJOINING");


        //Data
        for(Employee emp:employees){
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(emp.getId());
            row.createCell(1).setCellValue(emp.getName());
            row.createCell(2).setCellValue(emp.getEmail());
            row.createCell(3).setCellValue(emp.getDepartment());
            row.createCell(4).setCellValue(emp.getSalary());
            row.createCell(5).setCellValue(String.valueOf(emp.getDate_of_joining()));
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();

        return new ByteArrayInputStream(out.toByteArray());


    }


}
