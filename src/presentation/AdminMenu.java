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
            ConsoleUtils.printHeader("===== ADMIN MENU =====");
            ConsoleUtils.printRow("1. Quản lý PC");
            ConsoleUtils.printRow("2. Quản lý dịch vụ");
            ConsoleUtils.printRow("0. Thoát");
            ConsoleUtils.printLine();

            int choice = InputUtils.readInt("Chọn chức năng: ");
            switch (choice) {
                case 1 -> pcMenu();
                case 2 -> serviceMenu();
                case 0 -> { return; }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    // ================= PC =================
    private static void pcMenu() {
        while (true) {
            ConsoleUtils.printHeader("--- PC MENU ---");
            ConsoleUtils.printLine();
            ConsoleUtils.printRow("1. Hiển thị danh sách PC");
            ConsoleUtils.printRow("2. Thêm PC mới");
            ConsoleUtils.printRow("3. Sửa thông tin PC");
            ConsoleUtils.printRow("4. Xóa PC");
            ConsoleUtils.printRow("0. Quay lại");
            ConsoleUtils.printLine();

            int c = InputUtils.readInt("Chọn chức năng: ");
            switch (c) {
                case 1 -> showPC();
                case 2 -> addPC();
                case 3 -> updatePC();
                case 4 -> deletePC();
                case 0 -> { return; }
                default -> System.out.println("Lựa chọn không hợp lệ!");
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
        int id = InputUtils.readInt("Nhập ID: ");
        PC old = pcDAO.findById(id);

        if (old == null) {
            System.out.println("ID không tồn tại");
            return;
        }

        System.out.println("Thông tin cũ: " + old.getName());

        String name = InputUtils.readString("Name mới: ");
        String type = InputUtils.readString("Type mới: ");
        double price = InputUtils.readDouble("Price mới: ");

        old.setName(name);
        old.setType(type);
        old.setPricePerHour(price);

        pcDAO.update(old);
        System.out.println("Cập nhật PC thành công!");
    }

    private static void deletePC() {
        int id = InputUtils.readInt("Nhập ID: ");
        PC pc = pcDAO.findById(id);

        if (pc == null) {
            System.out.println("ID không tồn tại");
            return;
        }

        String confirm = InputUtils.readString("Bạn có chắc muốn xóa? (Y/N): ");
        if (confirm.equalsIgnoreCase("Y")) {
            pcDAO.delete(id);
            System.out.println("Đã xóa PC!");
        }
    }

    // ================= SERVICE =================
    private static void serviceMenu() {
        while (true) {
            ConsoleUtils.printHeader("--- SERVICE MENU ---");
            ConsoleUtils.printRow("1", "Hiển thị dịch vụ");
            ConsoleUtils.printRow("2", "Thêm dịch vụ");
            ConsoleUtils.printRow("3", "Sửa dịch vụ");
            ConsoleUtils.printRow("4", "Xóa dịch vụ");
            ConsoleUtils.printRow("0", "Quay lại");
            ConsoleUtils.printLine();

            int c = InputUtils.readInt("Chọn chức năng: ");
            switch (c) {
                case 1 -> showService();
                case 2 -> addService();
                case 3 -> updateService();
                case 4 -> deleteService();
                case 0 -> { return; }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void showService() {
        List<ServiceItem> list = serviceDAO.findAll();
        ConsoleUtils.printHeader("Danh sách dịch vụ");
        ConsoleUtils.printRow("ID", "Name", "Price", "Stock");
        ConsoleUtils.printLine();

        for (ServiceItem s : list) {
            ConsoleUtils.printRow(
                    String.valueOf(s.getId()),
                    s.getName(),
                    String.format("%.0f", s.getPrice()),
                    String.valueOf(s.getStock())
            );
        }
    }

    private static void addService() {
        String name = InputUtils.readString("Name: ");
        if (name.isEmpty()) {
            System.out.println("Không được để trống");
            return;
        }

        String desc = InputUtils.readString("Description: ");
        double price = InputUtils.readDouble("Price: ");
        int stock = InputUtils.readInt("Stock: ");

        ServiceItem s = new ServiceItem();
        s.setName(name);
        s.setDescription(desc);
        s.setPrice(price);
        s.setStock(stock);

        serviceDAO.insert(s);
        System.out.println("Thêm dịch vụ thành công!");
    }

    private static void updateService() {
        int id = InputUtils.readInt("Nhập ID: ");
        ServiceItem s = serviceDAO.findById(id);

        if (s == null) {
            System.out.println("ID không tồn tại");
            return;
        }

        double price = InputUtils.readDouble("Price mới: ");
        int stock = InputUtils.readInt("Stock mới: ");

        s.setPrice(price);
        s.setStock(stock);

        serviceDAO.update(s);
        System.out.println("Cập nhật dịch vụ thành công!");
    }

    private static void deleteService() {
        int id = InputUtils.readInt("Nhập ID: ");
        ServiceItem s = serviceDAO.findById(id);

        if (s == null) {
            System.out.println("ID không tồn tại");
            return;
        }

        String confirm = InputUtils.readString("Xác nhận xóa? (Y/N): ");
        if (confirm.equalsIgnoreCase("Y")) {
            serviceDAO.delete(id);
            System.out.println("Đã xóa dịch vụ!");
        }
    }
}
