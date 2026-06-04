package com.example.AdvanceCruds.Dao;

import com.example.AdvanceCruds.model.Employee_Project;
import com.example.AdvanceCruds.util.DBUtil;
import org.springframework.data.jpa.repository.query.JpqlQueryBuilder;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeProjectDao {

    // Assign employee to project
    public boolean addEmployeeToProject(Employee_Project emp_project) throws SQLException {
        String query = "Insert into employee_project (employee_id,project_id, assigned_date,role,rating) Values(?,?,?,?,?)";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)){

            ptmt.setInt(1,emp_project.getEmployee_id());
            ptmt.setInt(2,emp_project.getProject_id());
            ptmt.setDate(3, Date.valueOf(emp_project.getAssigned_date()));
            ptmt.setString(4,emp_project.getRole());
            ptmt.setInt(5,emp_project.getRating());

            int flag= ptmt.executeUpdate();
            return flag>0;
        }
    }

    // update rating
    public Employee_Project updateRatingOfEmp(int employee_id,int project_id,int rating)throws SQLException{
        String query = "Update employee_project set rating =? where employee_id = ? AND project_id=?";
        String selctQuery= "Select * from employee_project where employee_id =? And project_id=?";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)){
            ptmt.setInt(1,rating);
            ptmt.setInt(2,employee_id);
            ptmt.setInt(3,project_id);

            int update = ptmt.executeUpdate();
            if (update>0){
                PreparedStatement ptm = con.prepareStatement(selctQuery);
                ptm.setInt(1,employee_id);
                ptm.setInt(2,project_id);
                ResultSet rs = ptm.executeQuery();
                while(rs.next()){
                   return new Employee_Project(
                           rs.getInt("employee_id"),
                    rs.getInt("project_id"),
                           rs.getDate("assigned_date").toLocalDate(),
                    rs.getString("role"),
                     rs.getInt("rating")
                   );
                }
            }

        }
        return  null;
    }

    // Remove Employee
    public boolean deleteEmployeeById(int employee_id,int project_id)throws  SQLException{
        String query = "Delete from employee_project where employee_id=? AND project_id=?";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)){
            ptmt.setInt(1,employee_id);
            ptmt.setInt(2,project_id);
            int deleted = ptmt.executeUpdate();
            return  deleted>0;
        }
    }

    // Fetch All Project
    public List<Integer> getAllProjectOfEmployee(int employee_id) throws SQLException{
        List<Integer> p1 = new ArrayList<>();
        String query = "Select project_id from employee_Project where employee_id=?";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)){
            ptmt.setInt(1,employee_id);
            ResultSet ps = ptmt.executeQuery();
            while (ps.next()) {
                p1.add(ps.getInt("project_id"));
            }
        }
        return p1;
    }

    //fetch all employee working  in project
    public List<Integer> getAllEmployee(int project_id) throws SQLException{
        List<Integer> emp1 = new ArrayList<>();
        String query = "Select employee_id from employee_project where project_id=?";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement ptmt = con.prepareStatement(query)){
            ptmt.setInt(1,project_id);

            ResultSet rs = ptmt.executeQuery();
            while(rs.next()){
                emp1.add(rs.getInt("employee_id"));
            }
        }
        return emp1;
    }

}
