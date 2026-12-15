package fr.univtours.polytech.tpeval.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import fr.univtours.polytech.tpeval.model.GymClassBean;

public class GymClassDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/gymdb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "password"; 

    public List<GymClassBean> findAll() {
        Statement st = null;
        ResultSet rs = null;
        Connection connection = null;
        // Liste qui contiendra tous les cours 
        List<GymClassBean> classes = new ArrayList<>();

        // Connexion et exécution 
        try {
            // Requête SQL 
            final String sql = "SELECT * FROM gym_class;";

            // Connexion à la base de données
            connection = DriverManager.getConnection(URL, USER, PASSWORD);

            // Création du statement 
            st = connection.createStatement();

            // Execution de la requête 
            rs = st.executeQuery(sql);

            // Parcours des résultats 
            while(rs.next()) {
                GymClassBean gymClassBean = new GymClassBean();
                
                gymClassBean.setId(rs.getInt("id"));
                gymClassBean.setName(rs.getString("name"));
                gymClassBean.setCoach(rs.getString("coach"));
                gymClassBean.setAvailableSpot(rs.getInt("available_spots"));
                gymClassBean.setCategory(rs.getString("category"));
                gymClassBean.setDescription(rs.getString("description"));
                gymClassBean.setSchedule(rs.getString("schedule"));
                
                classes.add(gymClassBean);
            }            
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (connection != null) connection.close();
            }
            catch (Exception e) {
                throw new RuntimeException(e);
            }
        }


        return classes; 

    }

    public GymClassBean findById(int classId) {
    final String sql = "SELECT * FROM gym_class WHERE id = ?";

    try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
         PreparedStatement ps = connection.prepareStatement(sql)) {

        ps.setInt(1, classId);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                GymClassBean gymClassBean = new GymClassBean();
                gymClassBean.setId(rs.getInt("id"));
                gymClassBean.setName(rs.getString("name"));
                gymClassBean.setCoach(rs.getString("coach"));
                gymClassBean.setAvailableSpot(rs.getInt("available_spots"));
                gymClassBean.setCategory(rs.getString("category"));
                gymClassBean.setDescription(rs.getString("description"));
                gymClassBean.setSchedule(rs.getString("schedule"));
                return gymClassBean;
            }
            return null;
        }

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}


    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

     public boolean decrementSpots(int classId){
        final String sql = "UPDATE gym_class SET available_spots = available_spots - 1 WHERE id\n" + //
                                "= ? AND available_spots > 0 ";


        try {
            // Connexion à la base de données
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, classId);
            return ps.executeUpdate() > 0;

         } catch (Exception e) {
        throw new RuntimeException(e);
        }   
    }

    public boolean incrementSpots(int classId){
        final String sql = "UPDATE gym_class SET available_spots = available_spots + 1 WHERE id\n" + //
                                "= ? ";


        try {
            // Connexion à la base de données
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, classId);
            return ps.executeUpdate() > 0;

         } catch (Exception e) {
        throw new RuntimeException(e);
        }   
    }

}