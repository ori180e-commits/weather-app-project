package com.name.app.auth;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebFilter({"/weather", "/history", "/popular", "/save", "/admin"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

       
        boolean loggedIn = request.getSession(false) != null
                && request.getSession(false).getAttribute("username") != null;

        if (loggedIn) {
            boolean adminPage = "/admin".equals(request.getServletPath());
            boolean isAdmin = "admin".equals(request.getSession(false).getAttribute("role"));
            if (!adminPage || isAdmin) { 
                chain.doFilter(req, res);   
            } else {
                response.sendRedirect(request.getContextPath() + "/weather");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}
