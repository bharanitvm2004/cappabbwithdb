package com.example.servlet;

import java.io.*;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.example.dao.SeatDAO;

@WebServlet("/driverRequests")
public class DriverRequestServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        // session check
        if(session == null){
            out.println("Please login first");
            return;
        }

        String role = (String) session.getAttribute("role");

        // role check
        if(!"driver".equalsIgnoreCase(role)){
            out.println("Only driver can view requests");
            return;
        }

        try{

            List<String> requests = SeatDAO.getBookingRequests();

            if(requests.isEmpty()){
                out.println("No pending requests");
                return;
            }

            out.println("Pending Booking Requests:");

            for(String r : requests){
                out.println(r);
            }

        }catch(Exception e){

            e.printStackTrace();
            out.println("Error retrieving requests");

        }
    }
}