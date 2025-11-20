package com.travel.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.travel.dao.PlaceDAO;
import com.travel.model.Place;

public class UpdatePlaceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String country = req.getParameter("country");
        String description = req.getParameter("description");
        String visited = req.getParameter("visited");

        Place p = new Place(id, name, country, description, visited);
        PlaceDAO.updatePlace(p);

        res.sendRedirect("ListPlaceServlet");
    }
}
