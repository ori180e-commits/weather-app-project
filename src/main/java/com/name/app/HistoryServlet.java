package com.name.app;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.name.app.db.DatabaseManager;

@WebServlet("/history")
public class HistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = (String) request.getSession().getAttribute("username");


        List<String[]> rows = new ArrayList<>();

        String sql = "SELECT city, temp FROM searches WHERE username = ? ORDER BY id DESC";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                rows.add(new String[]{rs.getString("city"), rs.getString("temp")});
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        request.setAttribute("rows", rows);
        request.getRequestDispatcher("/WEB-INF/views/history.jsp").forward(request, response);
    }
}
