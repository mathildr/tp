package fr.univtours.polytech.tpeval.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import fr.univtours.polytech.tpeval.dao.GymClassDAO;
import fr.univtours.polytech.tpeval.model.BookingCartBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet({"/book", "/cart", "/cancel"}) 
public class BookingServlet extends HttpServlet {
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
            getCart(request.getSession());   // garantit que "cart" existe pour la JSP
            request.getRequestDispatcher("/cart.jsp").forward(request, response);
        } else {
            // /book et /cancel ne se font qu'en POST
            response.sendRedirect(request.getContextPath() + "/catalog");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String path = request.getServletPath();

        int classId;
        try {
            classId = Integer.parseInt(request.getParameter("classeId"));
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "classeId invalide");
            return;
        }

        BookingCartBean cart = getCart(request.getSession());

        System.out.println("Session : " + request.getSession().getId() + " / panier : " + cart.getAll().size());

        if (path.equals("/book")) {
            book(request, response, cart, classId);
        } else if (path.equals("/cancel")) {
            cancel(request, response, cart, classId);
            System.out.println("You have to add cancel method");
        }
        
    }

    
    private void cancel(HttpServletRequest request, HttpServletResponse response,
                        BookingCartBean cart, int classId) throws IOException {

        // On n'annule que si le cours est bien dans le panier,
        // sinon on rendrait une place qui n'a jamais été prise
        if (cart.containsClass(classId)) {
            gymClassDAO.incrementSpots(classId);
            cart.removeGymClass(classId);
            System.out.println("you have to implement cancel");
        }

        response.sendRedirect(request.getContextPath() + "/cart");
    }
        


    private void book(HttpServletRequest request, HttpServletResponse response,
                      BookingCartBean cart, int classId) throws ServletException, IOException {

        // Déjà réservé : on ne touche pas à la base
        if (cart.containsClass(classId)) {
            request.setAttribute("classes", gymClassDAO.findAll());
            request.setAttribute("error", "You already booked this class");
            request.getRequestDispatcher("/catalog.jsp").forward(request, response);
            return;
        }

        // Décrémente la place (retourne false si complet)
        boolean booked = gymClassDAO.decrementSpots(classId);
        if (!booked) {
            request.setAttribute("classes", gymClassDAO.findAll());
            request.setAttribute("error", "This class is full");
            request.getRequestDispatcher("/catalog.jsp").forward(request, response);
            return;
        }

        cart.addGymClass(gymClassDAO.findById(classId));
        response.sendRedirect(request.getContextPath() + "/cart");


        /* ---> Ce que j'avais fait avant d'ajouter /cart et /cancel
        int classId = Integer.parseInt(request.getParameter("classeId"));

        HttpSession session = request.getSession();

        BookingCartBean cart = (BookingCartBean) session.getAttribute("cart");

        if (cart == null) {
            cart = new BookingCartBean();
            session.setAttribute("LEGACY_DO_HEAD", cart);
        }


        if (cart.containsClass(classId)){
            request.setAttribute("classe", gymClassDAO.findAll());
            request.setAttribute("error", "You already booked this class");
            request.getRequestDispatcher("/catalog.jsp").forward(request, response);
            return;
        }

        if (!gymClassDAO.decrementSpots(classId)) {
            return;
        }

        cart.addGymClass(gymClassDAO.findById(classId));
        response.sendRedirect(request.getContextPath() + "/cart"); */
    }


   
}
