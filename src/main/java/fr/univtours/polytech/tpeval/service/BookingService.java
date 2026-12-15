package fr.univtours.polytech.tpeval.service;

import java.util.List;

import fr.univtours.polytech.tpeval.model.Booking;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@Stateless
public class BookingService {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("gymPU");

    public void saveAll(List<Booking> bookings) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            for (Booking b : bookings) {
                em.persist(b);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Booking> findByEmail(String email) {
        EntityManager em = emf.createEntityManager();
        return em.createQuery(
            "SELECT b FROM Booking b WHERE b.memberEmail = :email ORDER BY b.bookingDate DESC",
                Booking.class
            )
            .setParameter("email", email.trim())
            .getResultList();
    }
}
