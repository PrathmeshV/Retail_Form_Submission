package com.retailstore.controller;

import com.retailstore.dto.LoginDTO;
import com.retailstore.dto.UserDTO;
import com.retailstore.entity.User;
import com.retailstore.service.AuthService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private ModelMapper mapper;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDTO dto) {
        User u = authService.register(dto);
        return ResponseEntity.created(URI.create("/api/users/" + u.getUserId())).build();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
        String sid = authService.login(dto.getEmail(), dto.getPassword());
        return ResponseEntity.ok().header("X-Session-Id", sid).body("Logged in");
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("X-Session-Id") String sessionId) {
        authService.logout(sessionId);
        return ResponseEntity.ok("Logged out");
    }

    @GetMapping("/test")
    public String test() {
        return "Backend Connected Successfully!";
    }
}
