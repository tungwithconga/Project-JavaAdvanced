package service;

import model.User;

public interface UserService {
    void register(String username, String password, String fullName, String phone);
    User login(String username, String password);
}