package com.example.AdvanceCruds.Dao;

import com.example.AdvanceCruds.model.Employee;
import com.example.AdvanceCruds.util.DBUtil;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeDao {

    //------create employee---
    public boolean addEmployee(Employee emp) throws SQLException {
        String query ="Insert into employee(name,email,department,salary,date_of_joining)values(?,?,?,?,?)";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement pstmt = con.prepareStatement(query)) {

            pstmt.setString(1, emp.getName());
            pstmt.setString(2, emp.getEmail());
            pstmt.setString(3, emp.getDepartment());
            pstmt.setInt(4, emp.getSalary());
//            pstmt.setDate(5, Date.valueOf(emp.getDate_of_joining()));
            pstmt.setDate(5, Date.valueOf(emp.getDate_of_joining()!=null? emp.getDate_of_joining(): LocalDate.now()));
            return pstmt.executeUpdate()>0;

        }
    }
    // email exists
    public boolean isEmailExist(String email){
        String query = "SELECT 1 FROM employee WHERE email = ?";
        try(Connection con = DBUtil.getConnections();
        PreparedStatement ptmt = con.prepareStatement(query)) {
            ptmt.setString(1,email);
            try (ResultSet rs = ptmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    //------Get employee by id
    public Optional<Employee> getEmployeeById(int id) throws SQLException {

        String query = "Select * from employee where id = ?";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement pmt=con.prepareStatement(query)) {


            pmt.setInt(1, id);

            ResultSet rs = pmt.executeQuery();
            while (rs.next()) {
                return Optional.of(new Employee(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getInt("salary"),
                        rs.getDate("date_of_joining").toLocalDate()));
            }
        }
        return  Optional.empty();
    }


    //Get All employee-----
    public List<Employee> getAllEmployee() throws SQLException {
        List<Employee> e1 = new ArrayList<>();
        String query = "Select * from employee";

        try(Connection con = DBUtil.getConnections();
            PreparedStatement pmst = con.prepareStatement(query)) {
            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                e1.add(new Employee(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getInt("salary"),
                        rs.getDate("date_of_joining").toLocalDate()
                ));
            }
        }
        return e1;
    }

    // for deleteById-----
    public Boolean deleteById(int id) throws SQLException {

        String query = "Delete from employee where id=?";
        try(Connection con = DBUtil.getConnections();
            PreparedStatement pstmt = con.prepareStatement(query)) {
            pstmt.setInt(1, id);
            int val = pstmt.executeUpdate();
            return val > 0;
        }
    }

    // for update---
    public Employee UpdateSalaryAndDepartment(int id, int salary, String department) throws SQLException {
        String query="Update employee set salary=? , department=? where id =? ";
        String selectQuery = "SELECT * FROM employee WHERE id=?";


        try(Connection con = DBUtil.getConnections();
            PreparedStatement pt = con.prepareStatement(query)) {

            pt.setInt(1, salary);
            pt.setString(2, department);
            pt.setInt(3, id);

            int  updated = pt.executeUpdate();
            if(updated>0){
                PreparedStatement selectStmt = con.prepareStatement(selectQuery);
                selectStmt.setInt(1, id);
                ResultSet rs = selectStmt.executeQuery();

                if(rs.next()) {
                    return new Employee(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("department"),
                            rs.getInt("salary"),
                            rs.getDate("date_of_joining").toLocalDate()
                    );
                }
            }

        }
        return null;
    }
}
