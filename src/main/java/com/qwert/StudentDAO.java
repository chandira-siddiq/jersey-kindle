package com.qwert;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    String url = "jdbc:mysql://localhost:3307/studentdb";
    String user = "root";
    String password = "root";

    // Handles GET
    public List<Student> getAllStudent() {
        List<Student> allStudent = new ArrayList<>();
        try {
            String query = "SELECT * FROM STUDENTDATA";
            Connection con = DriverManager.getConnection(url, user, password);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String result = rs.getString("result");

                Student s = new Student(id, name, result);
                allStudent.add(s);
            }
            con.close();
            System.out.println("getAllStudent execution successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return allStudent;
    }

    // Handles POST
        public void addStudent(Student s) {
            String query = "INSERT INTO STUDENTDATA (id, name, result) VALUES (?, ?, ?)";
            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = con.prepareStatement(query)) {
                ps.setInt(1, s.getStudentId());
                ps.setString(2, s.getStudentName());
                ps.setString(3, s.getStudentResult());
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    System.out.println("Student added successfully" + s);
                } else {
                    System.out.println("Student insertiion failed");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        //Handles PUT
    public void updateStudent(Student s, int id){
        String query = "UPDATE  STUDENTDATA SET id = ?, name = ?, result = ? WHERE id = ?";
        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getStudentResult());
            ps.setInt(4, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student updated successfully" + s);
            } else {
                System.out.println("Student update failed" + id);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //Handles DELETE
    public boolean deleteStudent(int id) {
        String query = "DELETE FROM STUDENTDATA WHERE id = ?";
        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println("returnd from deleteStudent() mtd");
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


}