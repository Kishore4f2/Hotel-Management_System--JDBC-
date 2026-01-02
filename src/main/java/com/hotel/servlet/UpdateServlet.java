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

@WebServlet("/update")
public class UpdateServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String guestName = request.getParameter("guest_name");
        int roomNumber = Integer.parseInt(request.getParameter("room_number"));
        String contactNumber = request.getParameter("contact_number");

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE reservations SET guest_name=?, room_number=?, contact_number=? WHERE reservation_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, guestName);
            ps.setInt(2, roomNumber);
            ps.setString(3, contactNumber);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                response.sendRedirect("index.html?msg=update_success");
            } else {
                response.sendRedirect("update.html?msg=not_found");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("update.html?msg=error");
        }
    }
}
