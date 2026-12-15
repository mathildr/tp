package fr.univtours.polytech.tpeval.service;

import java.util.List;

import fr.univtours.polytech.tpeval.model.Booking;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class BookingService {

    @PersistenceContext(unitName = "gymdb")
    private EntityManager em;

    public void saveAll(List<Booking> bookings) {
        for (Booking b : bookings) {
            em.persist(b);
        }
    }

    public List<Booking> findByEmail(String email) {
        return em.createQuery(
                "SELECT b FROM Booking b WHERE b.memberEmail = :email ORDER BY b.bookingDate DESC",
                Booking.class)
            .setParameter("email", email.trim())
            .getResultList();
    }
}