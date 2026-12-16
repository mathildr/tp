package fr.univtours.polytech.tpeval.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.naming.NamingException;

import fr.univtours.polytech.tpeval.model.GymClassBean;

public class GymClassDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/gymdb";
    private static final String USER = "admin";
    private static final String PASSWORD = "admin"; 

    public static Connection createConnection() throws SQLException, NamingException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } catch (ClassNotFoundException ce) {
            ce.printStackTrace();
        }

        return null;
    }

    public List<GymClassBean> findAll() {
        Statement st = null;
        ResultSet rs = null;
        Connection connection = null;
        List<GymClassBean> classes = new ArrayList<>();

        try {
            final String sql = "SELECT * FROM gym_class;";
            connection = createConnection();
            st = connection.createStatement();
            rs = st.executeQuery(sql);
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
                if (connection != null) connection.close();
            }
            catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return classes; 
    }

    public GymClassBean findById(int classId) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection connection = null;
        GymClassBean gymClassBean = null;

        try {
            final String sql = "SELECT * FROM gym_class WHERE id = ?;";
            connection = createConnection();
            ps = connection.prepareStatement(sql);
            ps.setInt(1, classId);
            rs = ps.executeQuery();

            if (rs.next()) {
                gymClassBean = new GymClassBean();

                gymClassBean.setId(rs.getInt("id"));
                gymClassBean.setName(rs.getString("name"));
                gymClassBean.setCoach(rs.getString("coach"));
                gymClassBean.setAvailableSpot(rs.getInt("available_spots"));
                gymClassBean.setCategory(rs.getString("category"));
                gymClassBean.setDescription(rs.getString("description"));
                gymClassBean.setSchedule(rs.getString("schedule"));
            }
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (connection != null) connection.close();
            }
            catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return gymClassBean;
    }


     public boolean decrementSpots(int classId) {
        PreparedStatement ps = null;
        Connection connection = null;
        boolean updated = false;

        try {
            final String sql = "UPDATE gym_class SET available_spots = available_spots - 1 "
                            + "WHERE id = ? AND available_spots > 0;";
            connection = createConnection();
            ps = connection.prepareStatement(sql);
            ps.setInt(1, classId);
            updated = ps.executeUpdate() > 0;
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (ps != null) ps.close();
                if (connection != null) connection.close();
            }
            catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return updated;
    }

    public boolean incrementSpots(int classId) {
        PreparedStatement ps = null;
        Connection connection = null;
        boolean updated = false;

        try {
            final String sql = "UPDATE gym_class SET available_spots = available_spots + 1 "
                            + "WHERE id = ?;";
            connection = createConnection();
            ps = connection.prepareStatement(sql);
            ps.setInt(1, classId);
            updated = ps.executeUpdate() > 0;
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (ps != null) ps.close();
                if (connection != null) connection.close();
            }
            catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return updated;
    }

}