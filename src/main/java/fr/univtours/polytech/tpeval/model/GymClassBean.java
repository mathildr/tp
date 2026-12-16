package fr.univtours.polytech.tpeval.model;

import java.io.Serializable;

import jakarta.persistence.*;

@Entity
@Table(name = "gym_class")
public class GymClassBean implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idGymClass;

    @Column(name = "name")
    private String name;

    @Column(name = "coach")
    private String coach;

    @Column(name = "schedule")
    private String schedule;

    @Column(name = "category")
    private String category;

    @Column(name = "description")
    private String description;

    @Column(name = "available_spots")
    private Integer available_spots;


    public Integer getId() {
        return idGymClass;
    }

    public void setId(Integer idGymClass) {
        this.idGymClass = idGymClass;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCoach() {
        return coach;
    }

    public void setCoach(String coach) {
        this.coach = coach;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getAvailableSpot() {
        return available_spots;
    }

    public void setAvailableSpot(Integer available_spots) {
        this.available_spots = available_spots;
    }

    public int getPrice() {
    if (category.equalsIgnoreCase("premium")) {
        return 10;
    } else {
        return 5;
    }
}
}