package dao.impl;

import dao.PCDAO;
import model.PC;
import utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PCDAOImpl implements PCDAO {

    public List<PC> findAll() {
        List<PC> list = new ArrayList<>();
        String sql = "SELECT * FROM pcs";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                PC pc = new PC();
                pc.setId(rs.getInt("id"));
                pc.setName(rs.getString("name"));
                pc.setType(rs.getString("type"));
                pc.setPricePerHour(rs.getDouble("price_per_hour"));
                pc.setStatus(rs.getString("status"));
                list.add(pc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public PC findById(int id) {
        String sql = "SELECT * FROM pcs WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                PC pc = new PC();
                pc.setId(rs.getInt("id"));
                pc.setName(rs.getString("name"));
                pc.setType(rs.getString("type"));
                pc.setPricePerHour(rs.getDouble("price_per_hour"));
                pc.setStatus(rs.getString("status"));
                return pc;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void insert(PC pc) {
        String sql = "INSERT INTO pcs(name, type, price_per_hour, status) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pc.getName());
            ps.setString(2, pc.getType());
            ps.setDouble(3, pc.getPricePerHour());
            ps.setString(4, pc.getStatus());

            ps.executeUpdate();
            System.out.println("Them PC thanh cong");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(PC pc) {
        String sql = "UPDATE pcs SET name=?, type=?, price_per_hour=?, status=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pc.getName());
            ps.setString(2, pc.getType());
            ps.setDouble(3, pc.getPricePerHour());
            ps.setString(4, pc.getStatus());
            ps.setInt(5, pc.getId());

            ps.executeUpdate();
            System.out.println("Cap nhat thanh cong");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM pcs WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Xoa thanh cong");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}