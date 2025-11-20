package com.travel.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.travel.dao.PlaceDAO;
import com.travel.model.Place;

public class AddPlaceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String country = req.getParameter("country");
        String description = req.getParameter("description");
        String visited = req.getParameter("visited");

        Place p = new Place(0, name, country, description, visited);
        PlaceDAO.addPlace(p);

        res.sendRedirect("ListPlaceServlet");
    }
}
