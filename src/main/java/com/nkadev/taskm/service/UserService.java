package com.nkadev.taskm.service;

import com.nkadev.taskm.dao.UserDAO;
import com.nkadev.taskm.entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserDAO userDAO;

    private BCryptPasswordEncoder encoder= new BCryptPasswordEncoder(14);

    public Users register(Users user){
        if (userDAO.findByUsername(user.getUsername()) != null) {
            throw new RuntimeException("User already exists");
        }

        user.setPassword(encoder.encode(user.getPassword()));
        userDAO.insert(user);

        Users savedUser = userDAO.findByUsername(user.getUsername());
        savedUser.setPassword(null);
        return savedUser;
    }

    public void changePassword(String oldPassword, String newPassword, String username) {

        Users user = userDAO.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("User not found");
        }

        if (!encoder.matches(oldPassword, user.getPassword())) {
            throw new RuntimeException("Wrong password");
        }

        if (newPassword == null || newPassword.length() < 6) {
            throw new RuntimeException("Password too short");
        }

        user.setPassword(encoder.encode(newPassword));
        userDAO.update(user);
    }
}
