package service.impl;

import dao.UserDAO;
import dao.impl.UserDAOImpl;
import model.User;
import service.UserService;

import java.util.Scanner;

public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAOImpl();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void register(String username, String password, String fullName, String phone) {

        // Validate username
        while (username == null || username.trim().isEmpty() || username.length() < 4) {
            System.out.println("Username phải có ít nhất 4 ký tự và không được để trống");
            System.out.print("Nhập lại Username: ");
            username = sc.nextLine().trim();
        }
        if (userDAO.findByUsername(username) != null) {
            System.out.println("Username đã tồn tại, vui lòng nhập lại!");
            return;
        }

        // Validate password
        while (password == null || password.length() < 6) {
            System.out.println("Mật khẩu phải >= 6 ký tự");
            System.out.print("Nhập lại Password: ");
            password = sc.nextLine().trim();
        }

        // Validate full name
        while (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("Full name không được để trống");
            System.out.print("Nhập lại Full name: ");
            fullName = sc.nextLine().trim();
        }

        // Validate phone
        while (phone == null || !phone.matches("\\d{10,11}")) {
            System.out.println("Số điện thoại phải gồm 10–11 chữ số");
            System.out.print("Nhập lại Phone: ");
            phone = sc.nextLine().trim();
        }

        // Nếu tất cả hợp lệ thì tạo user
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("CUSTOMER");
        user.setFullName(fullName);
        user.setPhone(phone);
        user.setBalance(0);

        userDAO.insert(user);

        System.out.println("Đăng ký thành công (role = CUSTOMER)");
    }

    @Override
    public User login(String username, String password) {
        User user = userDAO.findByUsername(username);

        if (user == null) {
            System.out.println("Sai username");
            return null;
        }

        if (!user.getPassword().equals(password)) {
            System.out.println("Sai mật khẩu");
            return null;
        }

        return user;
    }
}
