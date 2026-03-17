package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import util.DBConnection;

public class StudentDAO {

    public void addStudent(int id, String name, String dept) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO student VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, dept);

            ps.executeUpdate();
            System.out.println("Student Added");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM student";

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getString(3)
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
