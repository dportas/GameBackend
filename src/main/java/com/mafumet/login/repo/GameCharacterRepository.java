package com.mafumet.login.repo;

import com.mafumet.login.repo.model.GameCharacter;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface GameCharacterRepository extends JpaRepository<GameCharacter, Long> {
    List<GameCharacter> findByUserId(Long userId);
}
