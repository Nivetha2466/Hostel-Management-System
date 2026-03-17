package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import util.DBConnection;

public class RoomDAO {

    public void addRoom(int id, String type, boolean available) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO room VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, type);
            ps.setBoolean(3, available);

            ps.executeUpdate();
            System.out.println("Room Added");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewRooms() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM room";

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getBoolean(3)
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}