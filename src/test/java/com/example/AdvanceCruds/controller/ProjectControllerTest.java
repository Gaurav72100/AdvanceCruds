package com.example.AdvanceCruds.controller;

import com.example.AdvanceCruds.model.Project;
import com.example.AdvanceCruds.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.sql.Array;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProjectControllerTest {

    @Mock
    private ProjectService projectService;
    @InjectMocks
    private ProjectController projectController;

    @Test
    void testCreateProjectSuccess(){
        Project mockProject = new Project(2,"Alpha_Project", LocalDate.of(2020,4,10),LocalDate.of(2022,10,11),240000);
        when(projectService.createProject(mockProject)).thenReturn(mockProject);
        ResponseEntity<Project> response = projectController.createdProject(mockProject);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED,response.getStatusCode());
        assertEquals(mockProject,response.getBody());
        verify(projectService).createProject(mockProject);
    }

    @Test
    void testUpdateBudget() throws SQLException {
        int id =2;
        int budget = 123456123;
        Project mockProject = new Project(id,"Alpha_Project", LocalDate.of(2020,4,10),LocalDate.of(2022,10,11),budget);
        when(projectService.updateBudget(id,budget)).thenReturn(mockProject);

        ResponseEntity<Project> response=projectController.updateBudget(id,budget);
        assertNotNull(response);
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(mockProject,response.getBody());
    }

    @Test
    void testDeleteProjectById() throws SQLException {
        int id = 2;
        when(projectService.deleteProject(id)).thenReturn(true);
        ResponseEntity<String> response = projectController.deleteProjectById(id);
        assertNotNull(response);
        assertEquals(HttpStatus.OK,response.getStatusCode());
    }

    @Test
    void testGetAllProject() throws SQLException {
        List<Project> mockList = Arrays.asList(new Project(2,"Alpha_Project", LocalDate.of(2020,4,10),LocalDate.of(2025,10,11),240000),
                                        new Project(3,"Alpha_Project2", LocalDate.of(2021,4,10),LocalDate.of(2022,10,11),1240000));

        when(projectService.getAllProject()).thenReturn(mockList);
        ResponseEntity<List<Project>> response = projectController.getAllProject();
        assertNotNull(response);
        assertEquals(HttpStatus.FOUND,response.getStatusCode());
        assertEquals(mockList,response.getBody());
    }

    @Test
    void testGetProjectById() throws SQLException {
        int getId = 5;
        Project mockProject = new Project(getId,"Alpha_Project", LocalDate.of(2020,4,10),LocalDate.of(2025,10,11),240000);

        when(projectService.getprojectById(getId)).thenReturn(mockProject);
        ResponseEntity<Project> response = projectController.projectGetById(getId);
        assertNotNull(response);
        assertEquals(HttpStatus.ACCEPTED,response.getStatusCode());
        assertEquals(mockProject,response.getBody());
    }

    @Test
    void testCountProject() throws SQLException {
        Map<String,Long> mockCount = new HashMap<>();
        mockCount.put("Rahul",4L);
        mockCount.put("Punit",5L);
        when(projectService.countEmployee()).thenReturn(mockCount);

        ResponseEntity<Map<String,Long>> response = projectController.countProjectOfEmployee();
        assertNotNull(response);
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(mockCount,response.getBody());
        verify(projectService).countEmployee();

    }
}
