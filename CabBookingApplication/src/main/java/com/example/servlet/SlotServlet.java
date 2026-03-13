package com.example.servlet;

import java.io.*;
import java.util.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.example.dao.SlotDAO;

@WebServlet("/selectSlot")
public class SlotServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null) {
            out.println("Login required");
            return;
        }

        String tripType = (String) session.getAttribute("tripType");

        List<String> slots = null;
        try {
            slots = SlotDAO.getSlots(tripType);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        out.println("Available Slots:");

        for (String s : slots) {
            out.println(s);
        }
    }
}