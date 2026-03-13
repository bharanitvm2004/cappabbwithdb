package com.example.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.example.dao.SeatDAO;

@WebServlet("/bookSeat")
public class BookSeatServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null) {
            out.println("Please login first");
            return;
        }

        String role = (String) session.getAttribute("role");
        if (!"passenger".equalsIgnoreCase(role)) {
            out.println("Only passengers can book seats");
            return;
        }

        String passenger = (String) session.getAttribute("user");
        int slotId = Integer.parseInt(request.getParameter("slotId"));
        String seatId = request.getParameter("seatId");

        try {
            // Check if any seat is already booked in this slot
            boolean anyBooked = SeatDAO.isAnySeatBooked(slotId);
            if (anyBooked) {
                out.println("This slot already has a booked seat. Cannot book another.");
                return;
            }

            // Book the seat
            SeatDAO.bookSeat(slotId, seatId, passenger);
            out.println("Seat " + seatId + " booked successfully in slot " + slotId);

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error booking seat");
        }
    }
}