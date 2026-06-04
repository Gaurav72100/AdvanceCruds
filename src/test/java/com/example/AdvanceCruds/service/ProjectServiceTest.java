package com.example.AdvanceCruds.service;

import com.example.AdvanceCruds.Dao.ProjectDao;
import com.example.AdvanceCruds.model.Project;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

    @InjectMocks
    private ProjectService projectService;
    @Mock
    private ProjectDao projectDao;

    @Test
    void testCreateProject() throws SQLException {
        Project project = new Project();
        project.setId(1);
        project.setName("Employee Management System");

        when(projectDao.createProject(project)).thenReturn(project);
        Project project1 = projectService.createProject(project);
        assertEquals(1,project1.getId());
        assertEquals("Employee Management System",project1.getName());
    }

    @Test
    void testCreateProjectException() throws SQLException {
        Project project = new Project();
        project.setId(1);
        project.setName("Test Project");
        when(projectDao.createProject(project)).thenThrow(new SQLException("Database Error"));
        assertThrows(RuntimeException.class,()->{
            projectService.createProject(project);
        });
    }

    @Test
    void testUpdateProject() throws SQLException {
        int id = 1;
        int budget = 100000;
        Project project = new Project(id,"Emp Project", LocalDate.of(2020,10,07),LocalDate.of(2021,11,05),budget);
        when(projectDao.updateBudget(id,budget)).thenReturn(project);

        Project project1 = projectService.updateBudget(id,budget);
        assertEquals(id,project1.getId());
        assertEquals(budget,project1.getBudget());
    }
    @Test
    void testDeleteProject() throws SQLException {
        int id=1;
        when(projectDao.deleteProject(id)).thenReturn(true);
        boolean result = projectService.deleteProject(id);
        assertTrue(result);
    }

    @Test
    void testProjectGetById() throws SQLException {
        int id = 2;
        Project project = new Project(id,"Student Project",LocalDate.of(2020,10,07),LocalDate.of(2021,11,05),100000);
        when(projectDao.getProjectById(id)).thenReturn(Optional.of(project));
        Project project1 = projectService.getprojectById(id);
        assertNotNull(project1);
        assertEquals(id,project.getId());
    }
    @Test
    void testGetAllProject() throws SQLException {
        Project project = new Project(1,"Emp Project", LocalDate.of(2020,10,07),LocalDate.of(2021,11,05),450000);
        Project project2 = new Project(1,"Emp2 Project", LocalDate.of(2020,10,07),LocalDate.of(2021,11,05),450000);

        List<Project> projectList = Arrays.asList(project,project2);
        when(projectDao.getAllProject()).thenReturn(projectList);

        List<Project> result = projectService.getAllProject();
        assertEquals(2,result.size());
        assertEquals("Emp2 Project",project2.getName());
    }

    @Test
    void testCountEmployeeOfProject() throws SQLException {
        Map<String,Long> map = new HashMap<>();
        map.put("Project_Name1",1L);
        map.put("Project_Name2",2L);

        when(projectDao.countEmployeeOnSameProject()).thenReturn(map);
        Map<String,Long> result=projectService.countEmployee();
        assertEquals(2,result.size());
        assertEquals(2l,map.get("Project_Name2"));
        assertEquals(1l,map.get("Project_Name1"));
    }
}