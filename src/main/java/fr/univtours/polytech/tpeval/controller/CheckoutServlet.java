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

    private boolean checkCartRules(BookingCartBean cart, HttpServletRequest request) {
        if (cart == null || cart.getAll().isEmpty()) {
            request.setAttribute("noBooking", "Your cart is empty.");
            return false;
        }
        if (cart.getAll().size() > 3) {
            request.setAttribute("notPossible","You cannot book more than 3 classes. Please cancel some classes.");
            return false;
        }
        return true;
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        BookingCartBean cart = (BookingCartBean) session.getAttribute("cart");

        checkCartRules(cart, request);

        if (cart != null) {
            request.setAttribute("items", cart.getAll());
            request.setAttribute("total", cart.getTotal());
        }
        else {
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
        }

        request.getRequestDispatcher("/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        BookingCartBean cart = (BookingCartBean) session.getAttribute("cart");

        if (!checkCartRules(cart, request)) {
                if (cart != null) {
                request.setAttribute("items", cart.getAll());
                request.setAttribute("total", cart.getTotal());
            }
            else {
                request.setAttribute("items", new ArrayList<GymClassBean>());
                request.setAttribute("total", 0);
            }
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        String name = request.getParameter("memberName");
        String email = request.getParameter("memberEmail");
        if (name == null || name.isEmpty() || email == null || email.isEmpty()) {
            request.getRequestDispatcher("/checkout.jsp").forward(request, response);
            return;
        }

        List<Booking> bookings = new ArrayList<>();
        for (GymClassBean gymClass : cart.getAll()) {
            Booking booking = new Booking();
            booking.setMemberName(name);
            booking.setMemberEmail(email);
            booking.setClassId(gymClass.getId());
            booking.setClassName(gymClass.getName());
            booking.setPrice(gymClass.getPrice());
            booking.setBookingDate(LocalDateTime.now());
            bookings.add(booking);
        }

        bookingService.saveAll(bookings); 

        request.setAttribute("memberName", name);
        request.setAttribute("bookings", bookings);
        request.setAttribute("total", cart.getTotal());

        request.getRequestDispatcher("/confirmation.jsp").forward(request, response);

        session.invalidate();
    }
}