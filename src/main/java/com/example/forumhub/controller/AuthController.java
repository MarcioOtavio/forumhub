package com.example.forumhub.controller;

import com.example.forumhub.model.User;
import com.example.forumhub.service.UserService;
import com.example.forumhub.security.JwtUtil;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, AuthenticationManager authManager, JwtUtil jwtUtil) {
        this.userService = userService;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterDto dto) {
        User u = new User();
        u.setUsername(dto.getUsername());
        u.setPassword(dto.getPassword());
        u.setDisplayName(dto.getDisplayName());
        userService.register(u);
        return ResponseEntity.ok(Map.of("message","user registered"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto dto) {
        var auth = new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword());
        authManager.authenticate(auth);
        String token = jwtUtil.generateToken(dto.getUsername());
        return ResponseEntity.ok(Map.of("token", token));
    }

    @Data
    public static class RegisterDto {
        private String username;
        private String password;
        private String displayName;
    }

    @Data
    public static class LoginDto {
        private String username;
        private String password;
    }
}
