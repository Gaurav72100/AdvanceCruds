package com.example.AdvanceCruds.controller;


import com.example.AdvanceCruds.model.Employee;
import com.example.AdvanceCruds.model.Project;
import com.example.AdvanceCruds.service.ProjectService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/project")
public class ProjectController {

    ProjectService projectService = new ProjectService();

    //create Project
    @PostMapping("/create")
    public ResponseEntity<Project> createdProject(@RequestBody Project project){
        Project project1=projectService.createProject(project);
        return new ResponseEntity<>(project1,HttpStatus.CREATED);
    }

   //update Project Budget
    @PutMapping("/{id}")
    public ResponseEntity<Project> updateBudget(@PathVariable int id, @RequestParam int budget) throws SQLException {
        Project project = projectService.updateBudget(id,budget);
        return  new ResponseEntity<>(project, HttpStatus.OK);
    }

    // delete by id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProjectById(@PathVariable int id) throws SQLException {
         boolean flag=projectService.deleteProject(id);
         if(flag){
             return  ResponseEntity.ok("Deleted Successfully");
         }
         else {
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found");
         }

    }
    //Fetch by id
    @GetMapping("/{id}")
    public ResponseEntity<Project> projectGetById(@PathVariable int id) throws SQLException {
        Project project = projectService.getprojectById(id);
        return  new ResponseEntity<>(project,HttpStatus.ACCEPTED);
    }

    //Fetch All Project
    @GetMapping("/getAll")
    public ResponseEntity<List<Project>> getAllProject() throws SQLException {
        List<Project> projects = projectService.getAllProject();
        return new ResponseEntity<>(projects,HttpStatus.FOUND);
    }

    //count project and employee
    @GetMapping("/count")
    public ResponseEntity<Map<String,Long>> countProjectOfEmployee() throws SQLException {
        Map<String,Long> countProject=projectService.countEmployee();
        return  new ResponseEntity<>(countProject,HttpStatus.OK);
    }

    // Download Csv
    @GetMapping("/projectcsv")
    public void projectCsvDownload(HttpServletResponse response) throws IOException, SQLException {
        List<Project> projects= projectService.getAllProject();
        PrintWriter writer = response.getWriter();
        writer.println("id,name,start_date,end_date,budget");
        for (Project project:projects){
            writer.println(project.getId()+","+project.getName()+","+project.getStart_date()+","+project.getEnd_date()+","+project.getBudget());
        }
        writer.flush();
    }

}
