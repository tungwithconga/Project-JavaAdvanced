package presentation;

import service.ReservationService;
import service.OrderService;
import service.impl.ReservationServiceImpl;
import service.impl.OrderServiceImpl;
import utils.ConsoleUtils;
import utils.InputUtils;

import java.util.Scanner;

public class StaffMenu {
    private static Scanner sc = new Scanner(System.in);
    private static ReservationService reservationService = new ReservationServiceImpl();
    private static OrderService orderService = new OrderServiceImpl();

    public static void menu() {
        while (true) {
            ConsoleUtils.printHeader("STAFF MENU");
            ConsoleUtils.printLine();
            ConsoleUtils.printRow("1. Xem yêu cầu đặt máy");
            ConsoleUtils.printRow("2. Xem đơn hàng F&B");
            ConsoleUtils.printRow("3. Cập nhật trạng thái đơn hàng F&B");
            ConsoleUtils.printRow("4. Cập nhật trạng thái đặt máy");
            ConsoleUtils.printRow("0. Quay lại");
            ConsoleUtils.printLine();
            int choice = InputUtils.readInt("Chọn chức năng: ");

            switch (choice) {
                case 1:
                    reservationService.showPending();
                    break;
                case 2:
                    orderService.showPending();
                    break;
                case 3:
                    orderService.updateStatus();
                    break;
                case 4:
                    reservationService.updateStatus();
                    break;

                case 0: return;
            }
        }
    }
}
