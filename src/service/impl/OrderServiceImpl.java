package service.impl;
import dao.impl.ServiceItemDAOImpl;
import model.ServiceItem;

import dao.impl.OrderDAOImpl;
import dao.impl.OrderItemDAOImpl;
import model.Order;
import model.OrderItem;
import service.OrderService;
import utils.ConsoleUtils;
import utils.InputUtils;

import java.util.List;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    private OrderDAOImpl orderDAO = new OrderDAOImpl();
    private OrderItemDAOImpl orderItemDAO = new OrderItemDAOImpl();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void createOrder(int userId) {
        ServiceItemDAOImpl serviceDAO = new ServiceItemDAOImpl();
        List<ServiceItem> services = serviceDAO.findAll();

        System.out.println("\n===== MENU DỊCH VỤ =====");
        System.out.printf("%-5s %-20s %-10s %-15s\n", "ID", "Tên món", "Giá", "Số lượng còn lại");
        System.out.println("-----------------------------------------------------------");

        for (ServiceItem s : services) {
            System.out.printf("%-5d %-20s %-10.0f %-15d\n",
                    s.getId(),
                    s.getName(),
                    s.getPrice(),
                    s.getStock());
        }

        Order o = new Order();
        o.setUserId(userId);
        o.setStatus("PENDING");
        orderDAO.insert(o);

        int serviceId = InputUtils.readInt("Nhập ID món ăn: ");
        ServiceItem service = serviceDAO.findById(serviceId);

        if (service == null) {
            System.out.println("ID dịch vụ không tồn tại!");
            return;
        }

        int quantity = InputUtils.readInt("Nhập số lượng: ");

        OrderItem item = new OrderItem();
        item.setOrderId(o.getId());
        item.setServiceItemId(serviceId);
        item.setQuantity(quantity);
        item.setPrice(service.getPrice());
        item.setItemName(service.getName());

        orderItemDAO.insert(item);

        System.out.println("Tạo đơn hàng thành công, trạng thái: PENDING");
    }


    @Override
    public void showOrders(int userId) {
        List<Order> list = orderDAO.findByUserId(userId);
        for (Order o : list) {
            System.out.println("Đơn hàng #" + o.getId() + " | User: " + o.getUserId() + " | Status: " + o.getStatus());
            List<OrderItem> items = orderItemDAO.findByOrderId(o.getId());
            for (OrderItem item : items) {
                System.out.printf("   - %s x%d\n", item.getItemName(), item.getQuantity()); // ✅ hiển thị tên món ăn
            }
        }
    }

    @Override
    public void showPending() {
        List<Order> orders = orderDAO.findPending();
        ConsoleUtils.printHeader("ĐƠN HÀNG F&B - PENDING");
        ConsoleUtils.printRow("OrderID", "UserID", "Trạng thái");
        ConsoleUtils.printLine();

        for (Order o : orders) {
            ConsoleUtils.printRow(
                    String.valueOf(o.getId()),
                    String.valueOf(o.getUserId()),
                    o.getStatus()
            );

            List<OrderItem> items = orderItemDAO.findByOrderId(o.getId());
            for (OrderItem item : items) {
                System.out.printf("   -> %s x%d (%.0f)\n",
                        item.getItemName(),
                        item.getQuantity(),
                        item.getPrice()
                );
            }
            ConsoleUtils.printLine();
        }
    }


    @Override
    public void updateStatus() {
        int orderId = InputUtils.readInt("Nhập ID đơn hàng cần cập nhật: ");
        System.out.println("Chọn trạng thái mới:");
        System.out.println("1. CONFIRMED");
        System.out.println("2. SERVING");
        System.out.println("3. DONE");
        int choice = InputUtils.readInt("Lựa chọn: ");

        String newStatus = null;
        switch (choice) {
            case 1: newStatus = "CONFIRMED"; break;
            case 2: newStatus = "SERVING"; break;
            case 3: newStatus = "DONE"; break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
                return;
        }

        orderDAO.updateStatus(orderId, newStatus);
        System.out.println("Đã cập nhật trạng thái đơn hàng #" + orderId + " thành " + newStatus);
    }

}
