package service;

public interface OrderService {
    void createOrder(int userId);
    void showOrders(int userId);
    void showPending();
    void updateStatus();
}

