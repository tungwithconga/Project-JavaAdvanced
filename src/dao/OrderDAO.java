package dao;

import model.Order;
import java.util.List;

public interface OrderDAO {
    void insert(Order o);
    List<Order> findPending();
    void updateStatus(int id, String status);
    List<Order> findByUserId(int userId);
}
