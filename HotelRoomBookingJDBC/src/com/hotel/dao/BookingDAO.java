package com.hotel.dao;
import com.hotel.db.DBConnection;
import java.sql.*;

public class BookingDAO {
	 public void viewRooms() {
	        try {
	            Connection con = DBConnection.getConnection();
	            String sql = "SELECT * FROM rooms";

	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery(sql);

	            System.out.println("\n--- Available Rooms ---");
	            while (rs.next()) {
	                System.out.println(
	                    rs.getInt("room_id") + " | " +
	                    rs.getString("type") + " | Rs." +
	                    rs.getDouble("price")
	                );
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Book a room
	    public void bookRoom(int roomId, String customerName) {
	        try {
	            Connection con = DBConnection.getConnection();

	            String sql = "INSERT INTO bookings(room_id, customer_name) VALUES(?,?)";
	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setInt(1, roomId);
	            ps.setString(2, customerName);
	            ps.executeUpdate();

	            System.out.println("Room Booked Successfully!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
