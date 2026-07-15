package com.gcmt.green_material_tracker.service;
import com.gcmt.green_material_tracker.dao.UserDao;
import com.gcmt.green_material_tracker.model.User;
import org.springframework.stereotype.Service;
@Service
public class UserService {
    private final UserDao dao;
    public UserService(UserDao dao) {
        this.dao = dao;
    }
    public boolean register(User u) {
        if (dao.findByEmail(u.getEmail()) != null) return false;
        return dao.save(u) > 0; // assuming save() returns int (rows affected)
    }
    public User login(String email, String password) {
        User user = dao.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}
