package presentation;

import dao.impl.PCDAOImpl;
import dao.impl.ServiceItemDAOImpl;
import model.PC;
import model.ServiceItem;
import utils.ConsoleUtils;
import utils.InputUtils;

import java.util.List;
import java.util.Scanner;

public class AdminMenu {

    private static Scanner sc = new Scanner(System.in);
    private static PCDAOImpl pcDAO = new PCDAOImpl();
    private static ServiceItemDAOImpl serviceDAO = new ServiceItemDAOImpl();

    public static void menu() {
        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Quan ly PC");
            System.out.println("2. Quan ly dich vu");
            System.out.println("0. Thoat");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    pcMenu();
                    break;
                case 2:
                    serviceMenu();
                    break;
                case 0:
                    return;
            }
        }
    }

    // ================= PC =================
    private static void pcMenu() {
        while (true) {
            System.out.println("\n--- PC MENU ---");
            System.out.println("1. Hien thi");
            System.out.println("2. Them");
            System.out.println("3. Sua");
            System.out.println("4. Xoa");
            System.out.println("0. Quay lai");

            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1: showPC(); break;
                case 2: addPC(); break;
                case 3: updatePC(); break;
                case 4: deletePC(); break;
                case 0: return;
            }
        }
    }

    private static void showPC() {
        List<PC> list = pcDAO.findAll();
        ConsoleUtils.printHeader("Danh sách PC");
        ConsoleUtils.printRow("ID", "Name", "Type", "Price", "Status");
        ConsoleUtils.printLine();

        for (PC pc : list) {
            ConsoleUtils.printRow(
                    String.valueOf(pc.getId()),
                    pc.getName(),
                    pc.getType(),
                    String.format("%.0f", pc.getPricePerHour()),
                    pc.getStatus()
            );
        }
    }

    private static void addPC() {
        String name = InputUtils.readString("Name: ");
        String type = InputUtils.readString("Type (STANDARD/VIP/STREAM): ");
        double price = InputUtils.readDouble("Price: ");

        PC pc = new PC();
        pc.setName(name);
        pc.setType(type);
        pc.setPricePerHour(price);
        pc.setStatus("AVAILABLE");

        pcDAO.insert(pc);
        System.out.println("Thêm PC thành công!");
    }


    private static void updatePC() {
        System.out.print("Nhap ID: ");
        int id = Integer.parseInt(sc.nextLine());

        PC old = pcDAO.findById(id);

        if (old == null) {
            System.out.println("ID khong ton tai");
            return;
        }

        System.out.println("Thong tin cu: " + old.getName());

        System.out.print("Name moi: ");
        String name = sc.nextLine();

        System.out.print("Type moi: ");
        String type = sc.nextLine();

        System.out.print("Price moi: ");
        double price = Double.parseDouble(sc.nextLine());

        old.setName(name);
        old.setType(type);
        old.setPricePerHour(price);

        pcDAO.update(old);
    }

    private static void deletePC() {
        System.out.print("Nhap ID: ");
        int id = Integer.parseInt(sc.nextLine());

        PC pc = pcDAO.findById(id);

        if (pc == null) {
            System.out.println("ID khong ton tai");
            return;
        }

        System.out.print("Ban co chac muon xoa? (Y/N): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("Y")) {
            pcDAO.delete(id);
        }
    }

    // ================= SERVICE =================
    private static void serviceMenu() {
        while (true) {
            System.out.println("\n--- SERVICE MENU ---");
            ConsoleUtils.printLine();
            System.out.println("1. Hien thi");
            System.out.println("2. Them");
            System.out.println("3. Sua");
            System.out.println("4. Xoa");
            System.out.println("0. Quay lai");
            ConsoleUtils.printLine();

            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1: showService(); break;
                case 2: addService(); break;
                case 3: updateService(); break;
                case 4: deleteService(); break;
                case 0: return;
            }
        }
    }

    private static void showService() {
        List<ServiceItem> list = serviceDAO.findAll();
        System.out.println("ID | Name | Price | Stock");

        for (ServiceItem s : list) {
            System.out.printf("%d | %s | %.0f | %d\n",
                    s.getId(), s.getName(), s.getPrice(), s.getStock());
        }
    }

    private static void addService() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        if (name.isEmpty()) {
            System.out.println("Khong duoc de trong");
            return;
        }

        System.out.print("Description: ");
        String desc = sc.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Stock: ");
        int stock = Integer.parseInt(sc.nextLine());

        ServiceItem s = new ServiceItem();
        s.setName(name);
        s.setDescription(desc);
        s.setPrice(price);
        s.setStock(stock);

        serviceDAO.insert(s);
    }

    private static void updateService() {
        System.out.print("Nhap ID: ");
        int id = Integer.parseInt(sc.nextLine());

        ServiceItem s = serviceDAO.findById(id);

        if (s == null) {
            System.out.println("ID khong ton tai");
            return;
        }

        System.out.print("Price moi: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Stock moi: ");
        int stock = Integer.parseInt(sc.nextLine());

        s.setPrice(price);
        s.setStock(stock);

        serviceDAO.update(s);
    }

    private static void deleteService() {
        System.out.print("Nhap ID: ");
        int id = Integer.parseInt(sc.nextLine());

        ServiceItem s = serviceDAO.findById(id);

        if (s == null) {
            System.out.println("ID khong ton tai");
            return;
        }

        System.out.print("Xac nhan xoa? (Y/N): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("Y")) {
            serviceDAO.delete(id);
        }
    }
}