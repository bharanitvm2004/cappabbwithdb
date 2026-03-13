
package com.example.servlet;

import java.io.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.example.dao.SeatDAO;

@WebServlet("/driverAction")
public class DriverActionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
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
            out.println("Only driver can perform this action");
            return;
        }

        String seatId = request.getParameter("seatId");
        int slotId = Integer.parseInt(request.getParameter("slotId"));
        String action = request.getParameter("action");

        try{

            if("accept".equalsIgnoreCase(action)){

                SeatDAO.confirmSeat(slotId, seatId);
                out.println("Seat Confirmed");

            }
            else if("reject".equalsIgnoreCase(action)){

                SeatDAO.rejectSeat(slotId, seatId);
                out.println("Seat Rejected");

            }
            else{

                out.println("Invalid Action");

            }

        }catch(Exception e){

            e.printStackTrace();
            out.println("Driver action failed");

        }
    }
}