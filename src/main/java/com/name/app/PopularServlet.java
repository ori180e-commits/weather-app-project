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


@WebServlet("/popular")
public class PopularServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        List<String[]> rows = new ArrayList<>();

        String sql = "SELECT city, COUNT(*) AS total FROM searches "
                + "GROUP BY city ORDER BY total DESC LIMIT 10";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                rows.add(new String[]{rs.getString("city"), rs.getString("total")});
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        request.setAttribute("rows", rows);
        request.getRequestDispatcher("/WEB-INF/views/popular.jsp").forward(request, response);
    }
}
