package fr.univtours.polytech.tpeval.model;

import java.util.ArrayList;
import java.util.List;

public class BookingCartBean {
    private List<GymClassBean> classes;

    public BookingCartBean() {
        this.classes = new ArrayList<>();
    }

    // Récupérer tous les cours du panier 
    public List<GymClassBean> getAll() {
        return this.classes;
    }

    // Ajouter une classe au panier 
    public void addGymClass(GymClassBean gymClassBean) {
        classes.add(gymClassBean);
    }

    public void removeGymClass(int classId) {
        for (int i = 0; i < classes.size(); i++) {
            if (classes.get(i).getId() == classId) {
                classes.remove(i);
                return;
            }
        }
    }

    // Vérifier si une classe est déjà dans le panier 
    public boolean containsClass(int classId) {
        for (GymClassBean gymClass : classes) {
            if (gymClass.getId() == classId) 
                return true;
        }
        return false;
    }

    public double getTotal() {
    double total = 0;
    for (GymClassBean c : classes) {
        total += c.getPrice();
    }
    return total;
}
}
