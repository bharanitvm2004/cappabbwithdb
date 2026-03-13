package com.example.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.example.dao.RouteDAO;

@WebServlet("/selectRoute")
public class RouteServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null) {
            out.println("Please login first");
            return;
        }

        String location = request.getParameter("location");
        String tripType = request.getParameter("tripType");

        session.setAttribute("location", location);
        session.setAttribute("tripType", tripType);

        try {

            ResultSet route = RouteDAO.getRoute(tripType);

            if (route.next()) {

                String pickup = route.getString("pickup");
                String drop = route.getString("drop_location");

                if (pickup.equals("PASSENGER_LOCATION")) {
                    pickup = location;
                }

                if (drop.equals("PASSENGER_LOCATION")) {
                    drop = location;
                }

                out.println("Pickup : " + pickup);
                out.println("Drop : " + drop);
            }

            out.println("Available Slots");

            ResultSet slots = RouteDAO.getSlots(tripType);

            while (slots.next()) {
                out.println(slots.getString("slotTime"));
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error loading route");
        }
    }
}