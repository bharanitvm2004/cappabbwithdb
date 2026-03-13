package com.example.servlet;

import java.io.*;
import java.util.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.example.dao.SeatDAO;

@WebServlet("/viewSeats")
public class ViewSeatsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        int slotId = Integer.parseInt(request.getParameter("slotId"));

        List<String> seats = null;
        try {
            seats = SeatDAO.getAvailableSeats(slotId);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        out.println("Available Seats in Slot " + slotId);

        for (String s : seats) {
            out.println(s);
        }
    }
}