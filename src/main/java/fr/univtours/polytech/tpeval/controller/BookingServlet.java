package fr.univtours.polytech.tpeval.controller;

import java.io.IOException;

import fr.univtours.polytech.tpeval.model.BookingCartBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/book") 
public class BookingServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));

        HttpSession session = request.getSession();

        BookingCartBean cart = (BookingCartBean) session.getAttribute("cart");

        if (cart == null) {
            cart = new BookingCartBean();
            session.setAttribute("LEGACY_DO_HEAD", cart);
        }
    }
}
