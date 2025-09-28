package com.mafumet.login.repo;

import com.mafumet.login.repo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Busca un usuario por email (único)
     */
    Optional<User> findByEmail(String email);

    /**
     * Comprueba si ya existe un usuario con ese email
     */
    boolean existsByEmail(String email);

    /**
     * Comprueba si ya existe un usuario con ese username
     */
    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);

}

