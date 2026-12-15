package fr.univtours.polytech.tpeval.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import fr.univtours.polytech.tpeval.model.Booking;
import fr.univtours.polytech.tpeval.model.BookingCartBean;
import fr.univtours.polytech.tpeval.model.GymClassBean;
import fr.univtours.polytech.tpeval.service.BookingService;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout") 
public class CheckoutServlet extends HttpServlet {

     @EJB
    private BookingService bookingService;

    private boolean checkCart(BookingCartBean cart, HttpServletRequest request) {
        if (cart == null || cart.getAll().isEmpty()) {
            request.setAttribute("message", "Your cart is empty.");
            return false;
        }
        if (cart.getAll().size() > 3) {
            request.setAttribute("error",
                    "You cannot book more than 3 classes. Please cancel some classes.");
            return false;
        }
        return true;
    }

    private void prepareAttribute(BookingCartBean cart, HttpServletRequest request) {
        if (cart != null) {
            request.setAttribute("items", cart.getAll());
            request.setAttribute("total", cart.getTotal());
        }
        else {
            request.setAttribute("items", List.of());
            request.setAttribute("total", 0);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupération du panier en session (sans en créer un s'il n'existe pas)
        HttpSession session = request.getSession();
        BookingCartBean cart = (BookingCartBean) session.getAttribute("cart");

        checkCart(cart, request);
        prepareAttribute(cart, request);

        request.getRequestDispatcher("/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        BookingCartBean cart = (BookingCartBean) session.getAttribute("cart");

        // 1. Mêmes règles qu'en GET
        if (!checkCart(cart, request)) {
            prepareAttribute(cart, request);
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        // 2. Nom et email obligatoires (à revérifier côté serveur)
        String name = request.getParameter("memberName");
        String email = request.getParameter("memberEmail");
        if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            request.setAttribute("formError", "Name and email are required.");
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        List<Booking> bookings = new ArrayList<>();
        for (GymClassBean gymClass : cart.getAll()) {
            Booking booking = new Booking();
            booking.setMemberName(name.trim());
            booking.setMemberEmail(email.trim());
            booking.setClassId(gymClass.getId());
            booking.setClassName(gymClass.getName());
            booking.setPrice(gymClass.getPrice());
            booking.setBookingDate(LocalDateTime.now());
            bookings.add(booking);
        }

        bookingService.saveAll(bookings);   // <-- em.persist de chaque booking


        // 4. Données pour confirmation.jsp, en attributs de requête
        request.setAttribute("memberName", name.trim());
        request.setAttribute("bookings", bookings);
        request.setAttribute("total", cart.getTotal());

        request.getRequestDispatcher("/confirmation.jsp").forward(request, response);

        // 5. Vidage de la session. On ne touche pas aux places : déjà décrémentées à /book
        session.invalidate();
    }
}