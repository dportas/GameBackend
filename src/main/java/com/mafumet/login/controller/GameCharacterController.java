package com.mafumet.login.controller;

import com.mafumet.login.repo.model.GameCharacter;
import com.mafumet.login.repo.model.User;
import com.mafumet.login.service.GameCharacterService;
import com.mafumet.login.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
public class GameCharacterController {

    private final GameCharacterService gameCharacterService;
    private final UserService userService;

    public GameCharacterController(GameCharacterService gameCharacterService, UserService userService) {
        this.gameCharacterService = gameCharacterService;
        this.userService = userService;
    }

    // 🔹 Listar personajes del usuario autenticado
    @GetMapping("/{userId}")
    public List<GameCharacter> getCharacters(@PathVariable Long userId) {
        User user = userService.getById(userId);
        return gameCharacterService.getCharactersByUser(user.getId());
    }


    @PostMapping
    public ResponseEntity<GameCharacter> createCharacter(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam String name,
            @RequestParam String clazz) {

        return userService.findByUsername(userDetails.getUsername())
                .map(user -> ResponseEntity.ok(gameCharacterService.createCharacter(user, name, clazz)))
                .orElse(ResponseEntity.status(404).build());
    }
}
