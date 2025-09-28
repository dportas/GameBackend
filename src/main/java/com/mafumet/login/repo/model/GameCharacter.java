package com.mafumet.login.repo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "gamecharacters")
public class GameCharacter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GAMECHARACTER_ID")
    private Long gameCharacterId;
    @Column(name = "NOMBRE")
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "USER_ID")
    private User user;

    // Getters y setters
    public Long getId() {
        return gameCharacterId;
    }

    public void setGameCharacterId(Long id) {
        this.gameCharacterId = id;
    }

    public String getName() {
        return nombre;
    }

    public void setName(String name) {
        this.nombre = name;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
