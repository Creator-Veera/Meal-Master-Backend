package com.creator_veera.mealmaster.service;


import com.creator_veera.mealmaster.dto.LoginRequest;
import com.creator_veera.mealmaster.dto.SignupRequest;
import com.creator_veera.mealmaster.dto.TokenResponse;
import com.creator_veera.mealmaster.entity.User;
import com.creator_veera.mealmaster.repository.UserRepository;
import com.creator_veera.mealmaster.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public TokenResponse signup(SignupRequest req) {
        if (userRepo.findByEmail(req.getEmail()).isPresent())
            throw new RuntimeException("Email already exists!");

        User user = new User();
        user.setEmail(req.getEmail());
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));

        userRepo.save(user);

        return new TokenResponse(jwtUtil.generateToken(req.getEmail()), req.getUsername());
    }

    public TokenResponse login(LoginRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword()))
            throw new RuntimeException("Invalid password");

        return new TokenResponse(jwtUtil.generateToken(req.getEmail()), req.getEmail());
    }
}
