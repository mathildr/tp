package fr.univtours.polytech.tpeval.controller;

import java.io.IOException;

import fr.univtours.polytech.tpeval.dao.GymClassDAO;
import fr.univtours.polytech.tpeval.model.BookingCartBean;
import fr.univtours.polytech.tpeval.service.BookingService;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet({"/book", "/cart", "/cancel"}) 
public class BookingServlet extends HttpServlet {
    @EJB
    private BookingService bookingService;

    private final GymClassDAO gymClassDAO = new GymClassDAO();

    private BookingCartBean getCart(HttpSession session) {
        BookingCartBean cart = (BookingCartBean) session.getAttribute("cart");
        if (cart == null) {
            cart = new BookingCartBean();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if (path.equals("/cart")) {
            getCart(request.getSession());
            request.getRequestDispatcher("/cart.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/catalog");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String path = request.getServletPath();
        String class_Id = request.getParameter("classeId");
        
        if (class_Id == null || class_Id.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/catalog");
            return;
        }

        int classId = Integer.parseInt(class_Id);
        BookingCartBean cart = getCart(request.getSession());

        if (path.equals("/book")) {
            book(request, response, cart, classId);
        } else if (path.equals("/cancel")) {
            cancel(request, response, cart, classId);
            System.out.println("You have to add cancel method");
        }
        
    }

    
    private void cancel(HttpServletRequest request, HttpServletResponse response,
                        BookingCartBean cart, int classId) throws IOException {

        if (cart.containsClass(classId)) {
            gymClassDAO.incrementSpots(classId);
            cart.removeGymClass(classId);
        }
        response.sendRedirect(request.getContextPath() + "/cart");
    }
        


    private void book(HttpServletRequest request, HttpServletResponse response,
                      BookingCartBean cart, int classId) throws ServletException, IOException {

        if (cart.containsClass(classId)) {
            request.setAttribute("classes", gymClassDAO.findAll());
            request.setAttribute("error", "You already booked this class !!");
            request.getRequestDispatcher("/catalog.jsp").forward(request, response);
            return;
        }

        boolean bookedClass = gymClassDAO.decrementSpots(classId);
        if (!bookedClass) {
            request.setAttribute("classes", gymClassDAO.findAll());
            request.setAttribute("error", "This class is full !!");
            request.getRequestDispatcher("/catalog.jsp").forward(request, response);
            return;
        }

        cart.addGymClass(gymClassDAO.findById(classId));
        response.sendRedirect(request.getContextPath() + "/cart");

    }


   
}
