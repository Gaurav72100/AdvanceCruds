package com.example.AdvanceCruds.service;

import com.example.AdvanceCruds.Dao.EmployeeDao;
import com.example.AdvanceCruds.model.Employee;
import net.bytebuddy.implementation.bytecode.Throw;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class employeeServiceTest {

   @InjectMocks
   private EmployeeService employeeService;
   @Mock
   private EmployeeDao employeeDao;


   @Test
   void testCreateEmployeeInvalidEmail(){
       Employee employee = new Employee();
       employee.setEmail("invalid email");
       //employee.setSalary(50000);

       assertThrows(IllegalArgumentException.class, () -> {
           employeeService.createEmployee(employee);
       });
   }

   @Test
   void testCreateEmployeeNegativeSalary(){
       Employee employee = new Employee();
       employee.setEmail("test@gmail.com");
       employee.setSalary(-12);
       assertThrows(IllegalArgumentException.class,()->{
           employeeService.createEmployee(employee);
       });
   }

   @Test
   void testCreateEmployeeIsEmailAlreadyExist(){
       Employee employee = new Employee();
       employee.setEmail("email@gmail.com");
       employee.setSalary(10000);

       when(employeeDao.isEmailExist(employee.getEmail())).thenReturn(true);
       assertThrows(IllegalArgumentException.class,()->{
           employeeService.createEmployee(employee);
       });

   }

   @Test
   void testCreateEmployeeSuccessfully() throws SQLException {
       Employee employee = new Employee();
       employee.setEmail("email@gmail.com");
       employee.setSalary(10000);

       when(employeeDao.isEmailExist(employee.getEmail())).thenReturn(false);
       when(employeeDao.addEmployee(employee)).thenReturn(true);
       boolean flag = employeeService.createEmployee(employee);
       assertTrue(flag);

   }

   @Test
   void  testGetByIdSuccessfully() throws SQLException {
       Employee emp = new Employee();
       emp.setId(1);
       emp.setEmail("test@gmail.com");

       when(employeeDao.getEmployeeById(emp.getId())).thenReturn(Optional.of(emp));
       Employee result = employeeService.getById(1);
       assertNotNull(result);
       assertEquals(1,emp.getId());
   }
   @Test
   void testEmployeeNotFound() throws SQLException {
       when(employeeDao.getEmployeeById(1)).thenReturn(Optional.empty());
        assertThrows(NoSuchElementException.class,()->{
           employeeService.getById(1);
        });
   }

   @Test
   void testGetAllEmployeesSuccess() throws SQLException {
     Employee employee = new Employee(1,"Ram Kumar","ram@gmail.com","developer",50000, LocalDate.of(2023,5,10));
       Employee employee2 = new Employee(2,"Rahul Kumar","rahul@gmail.com","Hr",5000, LocalDate.of(2022,9,11));

       List<Employee> list= Arrays.asList(employee, employee2);

       when(employeeDao.getAllEmployee()).thenReturn(list);
      List<Employee> result= employeeService.getAllEmployee();
      assertEquals(2,result.size());
      assertEquals("Ram Kumar",result.get(0).getName());
   }
   @Test
   void testGetAllEmployeesThrowException() throws SQLException {
       when(employeeDao.getAllEmployee())
               .thenThrow(new SQLException("Database Error"));

       assertThrows(SQLException.class,()->{
           employeeService.getAllEmployee();
       });
   }

   @Test
   void testDeleteByIdSuccess() throws SQLException {
       int emp_id=1;
       when(employeeDao.deleteById(1)).thenReturn(true);
       Boolean result= employeeService.deleteByid(1);
       assertTrue(result);
   }

   @Test
   void testDeleteByIdFailed() throws SQLException {
       int emp_id = 2;
       when(employeeDao.deleteById(2)).thenReturn(false);
       boolean result = employeeService.deleteByid(2);
       assertFalse(result);
   }

   @Test
   void testUpdateEmployeeData() throws SQLException {
       int id = 1;
       int salary = 10000;
       String department = "HR";
       Employee employee = new Employee(id,"Ram Kumar","ram@gmail.com",department,salary,LocalDate.of(2022,10,11));
       when(employeeDao.UpdateSalaryAndDepartment(id,salary,department)).thenReturn(employee);
       Employee result =employeeService.updateEmployeeData(id,salary,department);
       assertEquals(id,result.getId());
       assertEquals(salary,result.getSalary());
       assertEquals(department,result.getDepartment());
   }


}
