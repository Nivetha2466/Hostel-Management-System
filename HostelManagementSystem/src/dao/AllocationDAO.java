package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import util.DBConnection;

public class AllocationDAO {

    public void allocateRoom(int studentId, int roomId) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO allocation VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, studentId);
            ps.setInt(2, roomId);
            ps.executeUpdate();

            String update = "UPDATE room SET available=false WHERE roomId=?";
            PreparedStatement ps2 = con.prepareStatement(update);
            ps2.setInt(1, roomId);
            ps2.executeUpdate();

            System.out.println("Room Allocated");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}