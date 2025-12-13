package com.example.skillforge.Controller;

import com.example.skillforge.Model.Login;
import com.example.skillforge.Model.Users;
import com.example.skillforge.Services.JWTService;
import com.example.skillforge.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JWTService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Users user) {
        return ResponseEntity.ok(userService.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login login) {
        Users user = userService.validateUser(login.getEmail(), login.getPassword());
        String token = jwtService.generateToken(user.getEmail());
        return ResponseEntity.ok(token);
    }
}
