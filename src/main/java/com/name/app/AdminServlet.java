package com.name.app;

import com.name.app.db.DatabaseManager;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String[]> users = new ArrayList<>();
        List<String[]> searches = new ArrayList<>();

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement userQuery = conn.prepareStatement(
                     "SELECT username, role FROM users ORDER BY username");
             ResultSet userResults = userQuery.executeQuery()) {

            while (userResults.next()) {
                users.add(new String[]{
                        userResults.getString("username"),
                        userResults.getString("role")
                });
            }

            try (PreparedStatement searchQuery = conn.prepareStatement(
                    "SELECT id, username, city, temp FROM searches ORDER BY id DESC");
                 ResultSet searchResults = searchQuery.executeQuery()) {
                while (searchResults.next()) {
                    searches.add(new String[]{
                            searchResults.getString("id"),
                            searchResults.getString("username"),
                            searchResults.getString("city"),
                            searchResults.getString("temp")
                    });
                }
            }
        } catch (SQLException e) {
            throw new ServletException("Could not load admin information", e);
        }

        request.setAttribute("users", users);
        request.setAttribute("searches", searches);
        request.getRequestDispatcher("/WEB-INF/views/admin.jsp").forward(request, response);
    }
}
