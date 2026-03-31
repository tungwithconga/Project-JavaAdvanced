package dao.impl;

import dao.ReservationDAO;
import model.Reservation;
import utils.DatabaseConnection;

import java.sql.*;
import java.util.*;

public class ReservationDAOImpl implements ReservationDAO {
    @Override
    public void insert(Reservation r) {
        String sql = "INSERT INTO bookings(user_id, pc_id, start_time, end_time, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, r.getUserId());
            ps.setInt(2, r.getPcId());
            ps.setTimestamp(3, Timestamp.valueOf(r.getStartTime()));
            ps.setTimestamp(4, Timestamp.valueOf(r.getEndTime()));
            ps.setString(5, r.getStatus());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public List<Reservation> findPending() {
        List<Reservation> list = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE status='PENDING'";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setUserId(rs.getInt("user_id"));
                r.setPcId(rs.getInt("pc_id"));
                r.setStartTime(rs.getTimestamp("start_time").toLocalDateTime());
                r.setEndTime(rs.getTimestamp("end_time").toLocalDateTime());
                r.setStatus(rs.getString("status"));
                list.add(r);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }


    @Override
    public void updateStatus(int id, String status) {
        String sql = "UPDATE bookings SET status=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
