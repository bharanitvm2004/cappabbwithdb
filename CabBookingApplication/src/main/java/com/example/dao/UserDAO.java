package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.example.config.DBConnection;

public class UserDAO {

    public static boolean validateUser(String username,String password,String role){

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM users WHERE username=? AND password=? AND role=?");

            ps.setString(1,username);
            ps.setString(2,password);
            ps.setString(3,role);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return true;
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }
}