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
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Creer objet dao
        GymClassDAO gymClassDAO = new GymClassDAO();

        // Récuperer la liste des cours avec findall()
        List<GymClassBean> classes = gymClassDAO.findAll();

        // Transmettre la liste à catalogue.jsp
        request.setAttribute("classes", classes);
        
        // Faire le foward vers catalog.jsp
        request.getRequestDispatcher("/catalog.jsp").forward(request, response);
        
    }
}
