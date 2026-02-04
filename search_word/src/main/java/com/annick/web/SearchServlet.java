package com.annick.web;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String query = request.getParameter("query");

        if (query == null || query.trim().isEmpty()) {
            response.sendRedirect("search.jsp");
            return;
        }

        String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);

        String googleUrl = "https://www.google.com/search?q=" + encodedQuery;

        response.sendRedirect(googleUrl);
    }
}
