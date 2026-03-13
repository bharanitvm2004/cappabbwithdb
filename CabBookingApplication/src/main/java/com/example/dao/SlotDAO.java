package com.example.dao;

import com.example.config.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SlotDAO {

    // Get all slot times for a trip type
    public static List<String> getSlots(String tripType) throws Exception {
        List<String> slotTimes = new ArrayList<>();
        String sql = "SELECT slotTime FROM slots WHERE tripType=?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
        ps.setString(1, tripType);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            slotTimes.add(rs.getString("slotTime"));
        }
        return slotTimes;
    }

    // Get slot time by slotId
    public static String getSlotTimeById(int slotId) throws Exception {
        String sql = "SELECT slotTime FROM slots WHERE slotId=?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql);
        ps.setInt(1, slotId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getString("slotTime");
        }
        return null;
    }
}