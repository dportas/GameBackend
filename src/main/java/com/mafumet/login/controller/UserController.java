package com.mafumet.login.controller;

import com.mafumet.login.repo.model.User;
import com.mafumet.login.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> me(@AuthenticationPrincipal UserDetails userDetails) {
        return userService.me(userDetails.getUsername())
                .map(user -> {
                    Map<String, Object> body = new HashMap<>();
                    body.put("id", user.getId());
                    body.put("username", user.getUsername());
                    body.put("email", user.getEmail());
                    return ResponseEntity.ok(body);
                })
                .orElse(ResponseEntity.status(404).body(Map.of("error", "Usuario no encontrado")));
    }
}
