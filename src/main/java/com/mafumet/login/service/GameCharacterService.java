package com.mafumet.login.service;

import com.mafumet.login.repo.GameCharacterRepository;
import com.mafumet.login.repo.model.GameCharacter;
import com.mafumet.login.repo.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameCharacterService {

    private final GameCharacterRepository gameCharacterRepository;

    public GameCharacterService(GameCharacterRepository gameCharacterRepository) {
        this.gameCharacterRepository = gameCharacterRepository;
    }

    public List<GameCharacter> getCharactersByUser(Long id) {
        return gameCharacterRepository.findByUserId(id);
    }

    public GameCharacter createCharacter(User user, String name, String clazz) {
        GameCharacter gameCharacter = new GameCharacter();
        gameCharacter.setUser(user);
        gameCharacter.setName(name);
        return gameCharacterRepository.save(gameCharacter);
    }
}
