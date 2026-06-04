package com.example.AdvanceCruds.controller;

import com.example.AdvanceCruds.model.Employee;
import com.example.AdvanceCruds.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
@ExtendWith(MockitoExtension.class)

public class EmployeeControllerTest {

    private MockMvc mockMvc;

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private EmployeeController employeeController;

    private ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(employeeController).build();
    }

    @Test
    void testCreateEmployee() throws Exception {

        Employee employee = new Employee(
                1,
                "Rahul",
                "rahul@gmail.com",
                "IT",
                60000,
                LocalDate.of(2024, 1, 10)
        );

        //Employee employee = new Employee(1,"Punit Singh","plsingh2222","Hr",50000, LocalDate.of(2020,5,5));
        when(employeeService.createEmployee(any(Employee.class))).thenReturn(true);
        mockMvc.perform(post("/emp/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isOk())
                .andExpect(content().string("Created Successfully"));

    }

    @Test
    void testDeleteById() throws Exception {
        when(employeeService.deleteByid(any(Integer.class))).thenReturn(true);
        mockMvc.perform(delete("/emp/5"))
                .andExpect(status().isOk())
                .andExpect((ResultMatcher) content().string("Deleted Successfully"));

    }

    @Test
    void testGetEmployeeById() throws Exception {
        int id = 1;
        Employee mockEmployee = new Employee(id, "Rahul", "rahul@gmail.com", "IT", 60000, LocalDate.of(2024, 5, 10));
        when(employeeService.getById(id)).thenReturn(mockEmployee);

        ResponseEntity<Employee> response = employeeController.getEmployeeById(id);
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(mockEmployee, response.getBody());

        verify(employeeService, times(1)).getById(id);

    }
    @Test
    void testGetAllEmployee() throws SQLException {
        Employee mockEmployee = new Employee(1, "Rahul", "rahul@gmail.com", "IT", 60000, LocalDate.of(2024, 5, 10));
        Employee mockEmployee2 = new Employee(2, "Rahul", "rahul@gmail.com", "IT", 60000, LocalDate.of(2024, 5, 10));
        List<Employee> mockList= Arrays.asList(mockEmployee,mockEmployee2);
        when(employeeService.getAllEmployee()).thenReturn(mockList);

        ResponseEntity<List<Employee>> response = employeeController.getAllEmployee();
        assertNotNull(response);
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(mockList,response.getBody());

    }
    @Test
    void testUpdateDepartmentOfEmployee() throws SQLException {
        int mockId=5;
        String department = "HR";
        int salary = 50000;
        Employee mockEmployee = new Employee(mockId,"Rahul","rahul@gmail.com",department,salary,LocalDate.of(2020,5,10));
        when(employeeService.updateEmployeeData(mockId,salary,department)).thenReturn(mockEmployee);
        ResponseEntity<Employee> response = employeeController.updateData(mockId,salary,department);

        assertNotNull(response);
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(mockEmployee,response.getBody());
    }

}
