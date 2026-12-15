package fr.univtours.polytech.tpeval.controller;

import java.io.IOException;

import fr.univtours.polytech.tpeval.model.BookingCartBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout") 
public class CheckoutServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupération du panier en session (sans en créer un s'il n'existe pas)
        HttpSession session = request.getSession();
        BookingCartBean cart = (BookingCartBean) session.getAttribute("cart");

        if (cart == null || cart.getAll().isEmpty()) {
            request.setAttribute("message", "Your cart is empty.");
        } else if (cart.getAll().size() > 3) {
            request.setAttribute("error", "You cannot book more than 3 classes.");
        }

        request.getRequestDispatcher("/checkout.jsp").forward(request, response);
    }
}