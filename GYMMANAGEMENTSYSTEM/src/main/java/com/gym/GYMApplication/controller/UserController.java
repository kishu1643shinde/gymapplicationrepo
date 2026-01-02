package com.gym.GYMApplication.controller;

import com.gym.GYMApplication.entity.User;
import com.gym.GYMApplication.entity.Role;
import com.gym.GYMApplication.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService service;

    // Register API
    @PostMapping("/register")
    public String register(@RequestBody User user) {
    	    
        user.setRole(Role.USER); // Default role
        service.register(user);
        return "User Registered Successfully!";
    }

    // Login API
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        String token = service.login(user.getEmail(), user.getPassword());

        if (token == null) {
            return "Invalid Credentials!";
        }

        return "Bearer " + token;
    }

}
