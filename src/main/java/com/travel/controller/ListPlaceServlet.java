package com.travel.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;
import com.travel.dao.PlaceDAO;
import com.travel.model.Place;

public class ListPlaceServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        List<Place> list = PlaceDAO.getAllPlaces();
        req.setAttribute("list", list);
        RequestDispatcher rd = req.getRequestDispatcher("list-places.jsp");
        rd.forward(req, res);
    }
}
