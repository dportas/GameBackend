package com.mafumet.login.controller;

import com.mafumet.login.controller.dto.RegisterRequest;
import com.mafumet.login.controller.dto.JwtResponse;
import com.mafumet.login.repo.model.User;
import com.mafumet.login.repo.UserRepository;
import com.mafumet.login.security.jwt.JwtService;
import com.mafumet.login.service.PasswordValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/auth")
public class RegisterController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PasswordValidator passwordValidator;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            return ResponseEntity.badRequest().body("El usuario ya existe");
        }
        if (userRepository.existsByEmail(req.getEmail())) {
            return ResponseEntity.badRequest().body("El email ya está registrado");
        }
        if (!passwordValidator.isValid(req.getPassword())) {
            return ResponseEntity.badRequest().body("La contraseña no cumple los requisitos");
        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPasswordHash(passwordEncoder.encode(req.getPassword()));

        userRepository.save(user);


        String token = jwtService.generateToken(user.getUsername(), new HashMap<>());


        return ResponseEntity.ok(new JwtResponse(token, user.getUsername(), user.getEmail()));


    }
}
