package com.name.app;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import com.name.app.db.DatabaseManager;

@WebListener
public class AppInitListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement()) {


            stmt.execute("CREATE TABLE IF NOT EXISTS users ("
                    + "username VARCHAR(50) PRIMARY KEY,"
                    + "password VARCHAR(50) NOT NULL,"
                    + "role VARCHAR(20) NOT NULL DEFAULT 'user')");


            stmt.execute("ALTER TABLE users ADD COLUMN IF NOT EXISTS password VARCHAR(50)");
            stmt.execute("ALTER TABLE users ADD COLUMN IF NOT EXISTS role VARCHAR(20) NOT NULL DEFAULT 'user'");
            makePasswordHashOptional(conn, stmt);

            stmt.execute("CREATE TABLE IF NOT EXISTS searches ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "username VARCHAR(50) NOT NULL,"
                    + "city VARCHAR(100) NOT NULL,"
                    + "temp INT NOT NULL)");

            seedAdmin(sce, conn);
        } catch (SQLException e) {
            throw new RuntimeException("Could not create tables", e);
        }
    }

    private void seedAdmin(ServletContextEvent sce, Connection conn) throws SQLException {
        String username = System.getenv("WEATHERAPP_ADMIN_USERNAME");
        String password = System.getenv("WEATHERAPP_ADMIN_PASSWORD");
        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            sce.getServletContext().log(
                    "Admin account not configured; set WEATHERAPP_ADMIN_USERNAME and WEATHERAPP_ADMIN_PASSWORD.");
            return;
        }
        if (username.length() > 50 || password.length() > 50) {
            throw new IllegalStateException("Admin username and password must each be at most 50 characters.");
        }

        String sql = "MERGE INTO users (username, password, role) KEY(username) VALUES (?, ?, 'admin')";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.executeUpdate();
        }
    }

    private void makePasswordHashOptional(Connection conn, Statement stmt) throws SQLException {
        DatabaseMetaData metadata = conn.getMetaData();
        try (ResultSet columns = metadata.getColumns(
                conn.getCatalog(), conn.getSchema(), "USERS", "PASSWORD_HASH")) {
            if (columns.next() && "NO".equalsIgnoreCase(columns.getString("IS_NULLABLE"))) {
                stmt.execute("ALTER TABLE users ALTER COLUMN password_hash DROP NOT NULL");
            }
        }
    }
}
