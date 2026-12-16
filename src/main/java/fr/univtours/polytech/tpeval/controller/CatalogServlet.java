package fr.univtours.polytech.tpeval.controller;

import java.io.IOException;
import java.util.List;

import fr.univtours.polytech.tpeval.dao.GymClassDAO;
import fr.univtours.polytech.tpeval.model.GymClassBean;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = { "/catalog"}) 
public class CatalogServlet extends HttpServlet {

    GymClassDAO gymClassDAO = new GymClassDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<GymClassBean> classes = gymClassDAO.findAll();
        request.setAttribute("classes", classes);
        request.getRequestDispatcher("/catalog.jsp").forward(request, response);
        
    }
}
