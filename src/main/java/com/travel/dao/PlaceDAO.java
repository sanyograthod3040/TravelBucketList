package com.travel.dao;

import java.sql.*;
import java.util.*;
import com.travel.model.Place;

public class PlaceDAO {

    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/travel_db",
            "root",
            "root" 
        );
    }

    public static int addPlace(Place p) {
        int status = 0;
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO places(name, country, description, visited) VALUES(?, ?, ?, ?)"
            );
            ps.setString(1, p.getName());
            ps.setString(2, p.getCountry());
            ps.setString(3, p.getDescription());
            ps.setString(4, p.getVisited());
            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    public static List<Place> getAllPlaces() {
        List<Place> list = new ArrayList<>();
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM places");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Place(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("country"),
                    rs.getString("description"),
                    rs.getString("visited")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static Place getPlaceById(int id) {
        Place p = null;
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM places WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new Place(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("country"),
                    rs.getString("description"),
                    rs.getString("visited")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    public static int updatePlace(Place p) {
        int status = 0;
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE places SET name=?, country=?, description=?, visited=? WHERE id=?"
            );
            ps.setString(1, p.getName());
            ps.setString(2, p.getCountry());
            ps.setString(3, p.getDescription());
            ps.setString(4, p.getVisited());
            ps.setInt(5, p.getId());
            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    public static int deletePlace(int id) {
        int status = 0;
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM places WHERE id=?");
            ps.setInt(1, id);
            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}
