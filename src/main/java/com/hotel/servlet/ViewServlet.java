package com.hotel.servlet;

import com.hotel.util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/view")
public class ViewServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Map<String, String>> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM reservations";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, String> map = new HashMap<>();
                map.put("id", String.valueOf(rs.getInt("reservation_id")));
                map.put("name", rs.getString("guest_name"));
                map.put("room", String.valueOf(rs.getInt("room_number")));
                map.put("contact", rs.getString("contact_number"));
                map.put("date", rs.getString("reservation_date"));
                list.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("reservations", list);
        request.getRequestDispatcher("view.jsp").forward(request, response);
    }
}
