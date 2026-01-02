package com.hotel.servlet;

import com.hotel.util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/reserve")
public class ReserveServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String guestName = request.getParameter("guest_name");
        int roomNumber = Integer.parseInt(request.getParameter("room_number"));
        String contactNumber = request.getParameter("contact_number");

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO reservations (guest_name, room_number, contact_number) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, guestName);
            ps.setInt(2, roomNumber);
            ps.setString(3, contactNumber);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                response.sendRedirect("index.html?msg=success");
            } else {
                response.sendRedirect("reserve.html?msg=error");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("reserve.html?msg=exception");
        }
    }
}
