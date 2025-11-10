package dao;

import db.DBConnection;
import model.Tour;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TourDAO {
    public boolean addTour(Tour t) {
        String sql = "INSERT INTO tours(tour_name, destination, price, available_slots) VALUES(?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getTourName());
            ps.setString(2, t.getDestination());
            ps.setDouble(3, t.getPrice());
            ps.setInt(4, t.getAvailableSlots());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Tour> getAllTours() {
        List<Tour> tours = new ArrayList<>();
        String sql = "SELECT * FROM tours";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                tours.add(new Tour(
                        rs.getInt("tour_id"),
                        rs.getString("tour_name"),
                        rs.getString("destination"),
                        rs.getDouble("price"),
                        rs.getInt("available_slots")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tours;
    }

    public Tour getTourById(int id) {
        String sql = "SELECT * FROM tours WHERE tour_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Tour(rs.getInt("tour_id"),
                        rs.getString("tour_name"),
                        rs.getString("destination"),
                        rs.getDouble("price"),
                        rs.getInt("available_slots"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // optional: reduce slots after booking
    public boolean reduceSlots(int tourId, int seats) {
        String sql = "UPDATE tours SET available_slots = available_slots - ? WHERE tour_id = ? AND available_slots >= ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, seats);
            ps.setInt(2, tourId);
            ps.setInt(3, seats);
            int updated = ps.executeUpdate();
            return updated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
