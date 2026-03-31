package service.impl;

import dao.UserDAO;
import dao.impl.UserDAOImpl;
import model.User;
import service.UserService;

public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public void register(String username, String password, String fullName, String phone) {

        if (password.length() < 6) {
            System.out.println("Mat khau phai >= 6 ky tu");
            return;
        }

        if (userDAO.findByUsername(username) != null) {
            System.out.println("Username da ton tai");
            return;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        user.setRole("CUSTOMER");

        user.setFullName(fullName);
        user.setPhone(phone);
        user.setBalance(0);

        userDAO.insert(user);

        System.out.println("Dang ky thanh cong (role = CUSTOMER)");
    }

    @Override
    public User login(String username, String password) {

        User user = userDAO.findByUsername(username);

        if (user == null) {
            System.out.println("Sai username");
            return null;
        }

        if (!user.getPassword().equals(password)) {
            System.out.println("Sai mat khau");
            return null;
        }

        return user;
    }
}