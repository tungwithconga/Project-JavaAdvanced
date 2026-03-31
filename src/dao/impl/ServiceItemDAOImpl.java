package dao.impl;

import dao.ServiceItemDAO;
import model.ServiceItem;
import utils.DatabaseConnection;

import java.sql.*;
import java.util.*;

public class ServiceItemDAOImpl implements ServiceItemDAO {

    public List<ServiceItem> findAll() {
        List<ServiceItem> list = new ArrayList<>();
        String sql = "SELECT * FROM services";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                ServiceItem s = new ServiceItem();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setDescription(rs.getString("description"));
                s.setPrice(rs.getDouble("price"));
                s.setStock(rs.getInt("stock"));
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public ServiceItem findById(int id) {
        String sql = "SELECT * FROM services WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ServiceItem s = new ServiceItem();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setDescription(rs.getString("description"));
                s.setPrice(rs.getDouble("price"));
                s.setStock(rs.getInt("stock"));
                return s;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void insert(ServiceItem s) {
        String sql = "INSERT INTO services(name, description, price, stock) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getDescription());
            ps.setDouble(3, s.getPrice());
            ps.setInt(4, s.getStock());

            ps.executeUpdate();
            System.out.println("Them dich vu thanh cong");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(ServiceItem s) {
        String sql = "UPDATE services SET price=?, stock=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, s.getPrice());
            ps.setInt(2, s.getStock());
            ps.setInt(3, s.getId());

            ps.executeUpdate();
            System.out.println("Cap nhat thanh cong");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM services WHERE id=?";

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