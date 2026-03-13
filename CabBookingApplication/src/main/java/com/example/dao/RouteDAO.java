package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.example.config.DBConnection;

public class RouteDAO {

    public static ResultSet getRoute(String tripType){

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM routes WHERE tripType=?");

            ps.setString(1, tripType);

            return ps.executeQuery();

        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }

    public static ResultSet getSlots(String tripType){

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM slots WHERE tripType=?");

            ps.setString(1, tripType);

            return ps.executeQuery();

        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }
}