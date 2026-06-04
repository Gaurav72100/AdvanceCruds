package com.example.AdvanceCruds.Dao;

import com.example.AdvanceCruds.model.Project;
import com.example.AdvanceCruds.util.DBUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

public class ProjectDao {

    // create project
    public Project createProject(Project project) throws SQLException {

        // validation
        LocalDate startDate =  project.getStart_date();
        LocalDate endDate =  project.getEnd_date();

        if (endDate.isBefore(startDate) || endDate.isEqual(startDate)) {
            throw new IllegalArgumentException("Project end date must be after start date");
        }
        String query = " Insert into project(name,start_date,end_date,budget)values(?,?,?,?)";

        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)) {
            ptmt.setString(1, project.getName());
            ptmt.setDate(2, Date.valueOf(project.getStart_date()));
            ptmt.setDate(3, Date.valueOf(project.getEnd_date()));
            ptmt.setInt(4, project.getBudget());

            ptmt.executeUpdate();
            return  project;
        }

    }

    //UPDATE BUDGET------
    public Project updateBudget(int id,int budget) throws SQLException {
        String query = "update project set budget=? where id =?";
        String newQuery= "Select * from project where id = ?";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)) {

            ptmt.setInt(1, budget);
            ptmt.setInt(2,id);
            int updated = ptmt.executeUpdate();

            if (updated > 0){
                PreparedStatement selectStatement = con.prepareStatement(newQuery);
                selectStatement.setInt(1,id);
                ResultSet rs = selectStatement.executeQuery();
                while(rs.next()){
                    return  new Project(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDate("start_date").toLocalDate(),
                            rs.getDate("end_date").toLocalDate(),
                            rs.getInt("budget")
                    );
                }
            }
        }
        return  null;
    }

    //delete project-----
    public boolean deleteProject(int id) throws SQLException {
        String query = "Delete from project where id = ?";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setInt(1,id);
            int deleted = stmt.executeUpdate();
            return deleted > 0;
        }
    }

    //get project by id
    public Optional<Project> getProjectById(int id) throws SQLException {
        String query = "select * from project where id = ?";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)) {
            ptmt.setInt(1,id);
            ResultSet rs = ptmt.executeQuery();
            while (rs.next()) {
                Project project = new Project(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("start_date").toLocalDate(),
                        rs.getDate("end_date").toLocalDate(),
                        rs.getInt("budget")
                );
                return Optional.of(project);
            }
        }
        return  Optional.empty();
    }

    // fetch all project
    public List<Project> getAllProject() throws SQLException {
        List<Project> p1 = new ArrayList<>();
        String query = "Select * from project";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)) {

            ResultSet rs = ptmt.executeQuery();
            while (rs.next()) {
                p1.add(new Project(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("start_date").toLocalDate(),
                        rs.getDate("end_date").toLocalDate(),
                        rs.getInt("budget")));
            }
        }
        return p1;
    }

    // project wise employee count
    public Map<String,Long> countEmployeeOnSameProject()throws  SQLException{
        Map<String, Long> countEmpwithProject=new HashMap<>();
        String query = "Select p.name AS project_name , count(e.employee_id) AS employee_count " +
                "From project AS p " +
                " Left join employee_project e ON p.id = e.project_id " +
                "Group By p.id";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)){
            ResultSet rs = ptmt.executeQuery();
            while (rs.next()){
                String projectName = rs.getString("project_name");
                Long empCount = (long) rs.getInt("employee_count");

                countEmpwithProject.put(projectName,empCount);
            }
        }
        return countEmpwithProject;
    }
}
