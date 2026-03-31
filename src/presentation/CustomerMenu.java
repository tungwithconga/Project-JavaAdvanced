package presentation;

import service.ReservationService;
import service.OrderService;
import service.impl.ReservationServiceImpl;
import service.impl.OrderServiceImpl;
import utils.ConsoleUtils;
import utils.InputUtils;

import java.util.Scanner;

public class CustomerMenu {
    private static Scanner sc = new Scanner(System.in);
    private static ReservationService reservationService = new ReservationServiceImpl();
    private static OrderService orderService = new OrderServiceImpl();

    public static void menu(int userId) {
        while (true) {
            ConsoleUtils.printHeader("CUSTOMER MENU");
            ConsoleUtils.printLine();
            System.out.println("1. Đặt PC");
            System.out.println("2. Gọi đồ ăn");
            System.out.println("3. Xem đơn hàng");
            System.out.println("0. Quay lại");
            ConsoleUtils.printLine();

            int choice = InputUtils.readInt("Chọn chức năng: ");
            switch (choice) {
                case 1:
                    reservationService.bookPC(userId);
                    break;
                case 2:
                    orderService.createOrder(userId);
                    break;
                case 3:
                    orderService.showOrders(userId);
                    break;
                case 0: return;
            }
        }
    }
}

