package dao;

import model.OrderItem;
import java.util.List;

public interface OrderItemDAO {
    void insert(OrderItem item);
    List<OrderItem> findByOrderId(int orderId);
}
