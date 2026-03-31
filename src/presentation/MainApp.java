package presentation;

import model.User;
import service.UserService;
import service.impl.UserServiceImpl;
import utils.ConsoleUtils;
import utils.InputUtils;

import java.util.Scanner;

public class MainApp {

    private static Scanner sc = new Scanner(System.in);
    private static UserService userService = new UserServiceImpl();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== CYBER SYSTEM =====");
            ConsoleUtils.printLine();
            System.out.println("1. Dang nhap");
            System.out.println("2. Dang ky");
            System.out.println("0. Thoat");
            ConsoleUtils.printLine();
            int choice = InputUtils.readInt("Chọn chức năng: ");

            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    register();
                    break;
                case 0:
                    System.exit(0);
            }
        }
    }

    private static void login() {
        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        User user = userService.login(username, password);

        if (user == null) return;

        System.out.println("Đăng nhập thành công");

        switch (user.getRole()) {
            case "ADMIN":
                AdminMenu.menu();
                break;
            case "STAFF":
                StaffMenu.menu();
                break;
            case "CUSTOMER":
                CustomerMenu.menu(user.getId());
                break;
        }
    }



    private static void register() {
        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Full name: ");
        String fullName = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        userService.register(username, password, fullName, phone);
    }
}