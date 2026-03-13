package com.example.dao;

import com.example.config.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeatDAO {

    public static List<String> getAvailableSeats(int slotId) throws Exception {
        List<String> seats = new ArrayList<>();
        String sql = "SELECT seatId FROM seats WHERE slotId=? AND status='AVAILABLE'";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
        ps.setInt(1, slotId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            seats.add(rs.getString("seatId"));
        }
        return seats;
    }

    public static boolean isAnySeatBooked(int slotId) throws Exception {
        String sql = "SELECT COUNT(*) AS count FROM seats WHERE slotId=? AND status='BOOKED'";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
        ps.setInt(1, slotId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt("count") > 0;
        }
        return false;
    }

    public static void bookSeat(int slotId, String seatId, String passenger) throws Exception {
        String sql = "UPDATE seats SET passenger=?, status='BOOKED' WHERE slotId=? AND seatId=?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
        ps.setString(1, passenger);
        ps.setInt(2, slotId);
        ps.setString(3, seatId);
        ps.executeUpdate();
    }

    public static void confirmSeat(int slotId, String seatId) throws Exception {
        String sql = "UPDATE seats SET status='CONFIRMED' WHERE slotId=? AND seatId=?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
        ps.setInt(1, slotId);
        ps.setString(2, seatId);
        ps.executeUpdate();
    }

    public static void rejectSeat(int slotId, String seatId) throws Exception {
        String sql = "UPDATE seats SET status='AVAILABLE', passenger=NULL WHERE slotId=? AND seatId=?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
        ps.setInt(1, slotId);
        ps.setString(2, seatId);
        ps.executeUpdate();
    }

    public static List<String> getBookingRequests() throws Exception {
        List<String> requests = new ArrayList<>();
        String sql = "SELECT slotId, seatId, passenger FROM seats WHERE status='BOOKED'";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            String r = "Slot: " + rs.getInt("slotId") + ", Seat: " + rs.getString("seatId")
                    + ", Passenger: " + rs.getString("passenger");
            requests.add(r);
        }
        return requests;
    }
}