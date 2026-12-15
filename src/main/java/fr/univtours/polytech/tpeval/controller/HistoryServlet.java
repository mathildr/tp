package fr.univtours.polytech.tpeval.controller;

import java.io.IOException;
import java.util.List;

import fr.univtours.polytech.tpeval.model.Booking;
import fr.univtours.polytech.tpeval.service.BookingService;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/history")
public class HistoryServlet extends HttpServlet {
    @EJB
    private BookingService bookingService;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String email = request.getParameter("email");

        if (email != null && !email.isBlank()) {
            List<Booking> bookings = bookingService.findByEmail(email.trim()); 

            int totalPrice = 0;
            for (Booking b : bookings) {
                if (b.getPrice() != null) 
                    totalPrice += b.getPrice();
            }

            request.setAttribute("email", email.trim());
            request.setAttribute("bookings", bookings);
            request.setAttribute("searched", true);
            request.setAttribute("totalPrice", totalPrice);
        }
        else {
            request.setAttribute("searched", false);
        }
        request.getRequestDispatcher("/history.jsp").forward(request, response);
    }
}
