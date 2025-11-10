package com.example.videogames.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.videogames.Repository.GameRepository;
import com.example.videogames.domain.Game;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/games")
public class GameRestController {

  private final GameRepository gameRepository;

  public GameRestController(GameRepository gameRepository) {
    this.gameRepository = gameRepository;
  }

  @GetMapping
  public List<Game> getGames() {
    List<Game> allGames = new ArrayList<>();
    gameRepository.findAll().forEach(allGames::add);
    return allGames;
  }

  @GetMapping("/toprated")
  public List<Game> getTopRatedGames() {
    List<Game> allGames = new ArrayList<>();
    gameRepository.findAll().forEach(allGames::add);
    return allGames.stream().sorted((g1, g2) -> Double.compare(g2.getRating(), g1.getRating())).limit(5).toList();
  }

  @PostMapping
  public Game addGame(@Valid @RequestBody Game game) {
    return gameRepository.save(game);
  }

  @GetMapping("/{id}")
  public Game getGame(@PathVariable Long id) {
    return gameRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Invalid game Id:" + id));
  }

  @PostMapping("/{id}")
  public Game updateGameWithPost(@PathVariable Long id, @RequestBody Game game) {
    game.setGameId(id);
    return gameRepository.save(game);
  }

  @PostMapping("/{id}/delete")
  public void deleteGameViaPost(@PathVariable Long id) {
    gameRepository.deleteById(id);
  }

}