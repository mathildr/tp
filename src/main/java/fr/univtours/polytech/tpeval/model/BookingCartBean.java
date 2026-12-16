package fr.univtours.polytech.tpeval.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BookingCartBean implements Serializable {
    private List<GymClassBean> classes = new ArrayList<>();;

    public BookingCartBean() {}

    public List<GymClassBean> getAll() {
        return this.classes;
    }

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

    public boolean containsClass(int classId) {
        for (GymClassBean gymClass : classes) {
            if (gymClass.getId() == classId) 
                return true;
        }
        return false;
    }

    public int getTotal() {
        int total = 0;
        for (GymClassBean c : classes) {
            total += c.getPrice();
        }
        return total;
    }
}
