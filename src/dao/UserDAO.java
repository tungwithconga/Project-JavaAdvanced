package dao;

import model.User;

public interface UserDAO {
    User findByUsername(String username);
    void insert(User user);
}