package com.example.AdvanceCruds.service;

import com.example.AdvanceCruds.Dao.ProjectDao;
import com.example.AdvanceCruds.model.Project;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProjectService {

    ProjectDao projectDao = new ProjectDao();

    //create Project
    public  Project createProject(Project project){
       try{
         return projectDao.createProject(project);

       } catch (SQLException e) {
           throw new RuntimeException(e);
       }

    }

    //update budget
    public Project updateBudget(int id,int budget) throws SQLException {
        Project updated = projectDao.updateBudget(id,budget);
        return  updated;
    }

    //delete project
    public boolean deleteProject(int id) throws SQLException {
        return projectDao.deleteProject(id);

    }
    //project Get By id
    public Project getprojectById(int id) throws SQLException {
        Optional<Project> project = projectDao.getProjectById(id);
        return  project.get();
    }
    //Get All Project
    public List<Project> getAllProject() throws SQLException {
        return  projectDao.getAllProject();
    }

    //count employee based on project
    public Map<String,Long> countEmployee() throws SQLException {
        return projectDao.countEmployeeOnSameProject();
    }
}

