package com.travel.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.travel.dao.PlaceDAO;

public class DeletePlaceServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        PlaceDAO.deletePlace(id);

        res.sendRedirect("ListPlaceServlet");
    }
}
