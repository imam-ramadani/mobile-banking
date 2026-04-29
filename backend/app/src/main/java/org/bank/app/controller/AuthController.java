package org.bank.app.controller;

import org.bank.app.entity.User;
import org.bank.app.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User user) {

        if (user.getUsername().equals("admin") && user.getPassword().equals("123")) {
            String token = jwtUtil.generateToken(user.getUsername());
            return Map.of("token", token);
        }

        throw new RuntimeException("Invalid login");
    }
}
