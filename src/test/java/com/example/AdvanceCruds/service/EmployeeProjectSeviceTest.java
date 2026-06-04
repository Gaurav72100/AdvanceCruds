package com.example.AdvanceCruds.service;

import com.example.AdvanceCruds.Dao.EmployeeProjectDao;
import com.example.AdvanceCruds.model.Employee_Project;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.Extension;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeProjectSeviceTest {

    @InjectMocks
    private EmployeeProjectSevice employeeProjectSevice;
    @Mock
    private EmployeeProjectDao employeeProjectDao;

    @Test
    void testAsignProjectToEmployee() throws SQLException {
        Employee_Project employeeProject = new Employee_Project();
       employeeProject.setEmployee_id(1);
       employeeProject.setProject_id(4);
       employeeProject.setRating(5);
       when(employeeProjectDao.addEmployeeToProject(employeeProject)).thenReturn(true);
          boolean result = employeeProjectSevice.asignProjectToEmployee(employeeProject);
          assertTrue(result);
    }

    // invalid number
    @Test
    void testForValidRating() throws SQLException {
        Employee_Project employeeProject = new Employee_Project();
        employeeProject.setRating(6);// write number in between 1 To 5 range
        when(employeeProjectDao.addEmployeeToProject(employeeProject)).thenReturn(false);
        boolean result = employeeProjectSevice.asignProjectToEmployee(employeeProject);
        assertFalse(result);
    }

    @Test
    void updateRating() throws SQLException {
        int employee_id=1;
        int project_id=4;
        int update_rating = 3;
        Employee_Project employeeProject = new Employee_Project(employee_id,project_id, LocalDate.of(2020,05,11),"Hr",update_rating);
        when(employeeProjectDao.updateRatingOfEmp(employee_id,project_id,update_rating)).thenReturn(employeeProject);
        Employee_Project result = employeeProjectSevice.updateRating(employee_id,project_id,update_rating);
        assertEquals(employee_id,employeeProject.getEmployee_id());
        assertEquals(project_id,employeeProject.getProject_id());
        assertEquals(update_rating,employeeProject.getRating());
    }

    @Test
    void testDeleteEmployeeFromProject() throws SQLException {
        int empId=1;
        int projectId=4;
        when(employeeProjectDao.deleteEmployeeById(empId,projectId)).thenReturn(true);
        boolean result = employeeProjectSevice.deleteEmployeeFromProject(empId,projectId);
        assertTrue(result);
    }

    @Test
    void testAllProjectOfAEmployee() throws SQLException {
        int emplpyee_id=1;
        List<Integer> projectList = Arrays.asList(4,3,7);
        when(employeeProjectDao.getAllProjectOfEmployee(emplpyee_id)).thenReturn(projectList);
        List<Integer> result = employeeProjectSevice.allProjectOfAEmployee(emplpyee_id);
        assertEquals(3,result.size());
        assertEquals(4,result.get(0));
        assertEquals(3,result.get(1));
    }

    @Test
    void testAllEmployeeInAProject() throws SQLException {
        int project_id =4;
        List<Integer> employeeeList = Arrays.asList(1,2);
        when(employeeProjectDao.getAllEmployee(project_id)).thenReturn(employeeeList);
        List<Integer> result = employeeProjectSevice.allEmployeeInAProject(project_id);
        assertEquals(2,result.size());
    }
}