package com.jtspringproject.JtSpringProject.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jtspringproject.JtSpringProject.dao.userDao;
import com.jtspringproject.JtSpringProject.models.User;

@Service
public class userService {

    @Autowired
    private userDao userDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ REQUIRED BY SPRING SECURITY
    public User getUserByUsername(String username) {
        return userDao.getUserByUsername(username);
    }

    // ✅ REQUIRED BY UserController (LOGIN)
    public User validateUser(String username, String rawPassword) {
        User user = userDao.getUserByUsername(username);
        if (user == null) return null;

        if (passwordEncoder.matches(rawPassword, user.getPassword())) {
            return user;
        }
        return null;
    }

    // ✅ REQUIRED BY UserController (REGISTER)
    public boolean checkUserExists(String username) {
        return userDao.userExists(username);
    }

    // ✅ REQUIRED BY UserController (REGISTER)
    public User addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // bcrypt
        return userDao.saveUser(user);
    }

    // ✅ REQUIRED BY AdminController
    public List<User> getUsers() {
        return userDao.getAllUser();
    }
}

