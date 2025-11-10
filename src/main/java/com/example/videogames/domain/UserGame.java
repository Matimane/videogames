package com.example.videogames.domain;

import jakarta.persistence.*;

@Entity
public class UserGame {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userGameId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "game_id")
    private Game game;

    private String owningStatus; // Omistettu tai wishlistattu

    public UserGame() {
    }

    public UserGame(User user, Game game, String owningStatus) {
        this.user = user;
        this.game = game;
        this.owningStatus = owningStatus;
    }

    public Long getUserGameId() {
        return userGameId;
    }

    public User getUser() {
        return user;
    }

    public Game getGame() {
        return game;
    }

    public String getOwningStatus() {
        return owningStatus;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public void setOwningStatus(String owningStatus) {
        this.owningStatus = owningStatus;
    }
}
