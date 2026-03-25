package com.qwert;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlienDAO {
    private final String url = "jdbc:mysql://localhost:3307/aliendb";
    private final String username = "root";
    private final String password = "root";

    public Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(url, username, password);
    }

    public List<Alien> getAliens() {
        List<Alien> aliens = new ArrayList<>();
        String query = "SELECT * FROM aliendata";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                Alien a = new Alien();
                a.setAlienId(rs.getString("alienId"));
                a.setAlienName(rs.getString("alienName"));
                a.setAlienColor(rs.getString("alienColor"));
                aliens.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return aliens;
    }

    public Alien getAlien(String id) {
        String query = "SELECT * FROM aliendata WHERE alienId = ?";
        try (Connection con = getConnection();
             PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, id);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    Alien a = new Alien();
                    a.setAlienId(rs.getString("alienId"));
                    a.setAlienName(rs.getString("alienName"));
                    a.setAlienColor(rs.getString("alienColor"));
                    return a;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void createAlien(Alien a) {
        String query = "INSERT INTO aliendata (alienId, alienName, alienColor) VALUES (?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, a.getAlienId());
            st.setString(2, a.getAlienName());
            st.setString(3, a.getAlienColor());
            st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateAlien(Alien a) {
        String query = "UPDATE aliendata SET alienName = ?, alienColor = ? WHERE alienId = ?";
        try (Connection con = getConnection();
             PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, a.getAlienName());
            st.setString(2, a.getAlienColor());
            st.setString(3, a.getAlienId());
            st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAlien(String id) {
        String query = "DELETE FROM aliendata WHERE alienId = ?";
        try (Connection con = getConnection();
             PreparedStatement st = con.prepareStatement(query)) {
            st.setString(1, id);
            st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
