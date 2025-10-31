package com.universe.service;

import com.universe.model.User;
import com.universe.repository.UserRepository;
import com.universe.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired private UserRepository userRepo;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private BCryptPasswordEncoder encoder;

    public String register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);
        return "User Registered Successfully";
    }

    public String login(User user) {
        Optional<User> u = userRepo.findByUsername(user.getUsername());
        if (u.isPresent() && encoder.matches(user.getPassword(), u.get().getPassword())) {
            return jwtUtil.generateToken(user.getUsername());
        }
        return "Invalid Credentials";
    }
}
