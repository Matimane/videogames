package com.example.videogames.web;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.videogames.Repository.GameRepository;
import com.example.videogames.domain.Game;

import jakarta.validation.Valid;

@Controller
public class GameController {

    private final GameRepository gameRepository;

    public GameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

@GetMapping("/games")
public String showGames(@RequestParam(required = false) String genre, Model model) {
    List<Game> allGames = new ArrayList<>();
    gameRepository.findAll().forEach(allGames::add);

    // Filtteröi genren mukaan
    if (genre != null && !genre.isEmpty()) {
        allGames = allGames.stream().filter(g -> genre.equals(g.getGenre())).toList();
    }

    model.addAttribute("games", allGames);

    // Top 5 peli lista
    List<Game> topRatedGames = allGames.stream().sorted((g1, g2) -> Double.compare(g2.getRating(), g1.getRating())).limit(5).toList();
    model.addAttribute("topRatedGames", topRatedGames);

    List<String> genres = ((Collection<Game>) gameRepository.findAll()).stream().map(Game::getGenre).distinct().toList();
    model.addAttribute("genres", genres);

    return "games";
}

    @GetMapping("/games/add")
    public String showAddGameForm(Model model) {
        model.addAttribute("game", new Game());
        return "addGame";
    }

    @PostMapping("/games/save")
    public String saveGame(@Valid @ModelAttribute("game") Game game, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "addGame"; // en ymmärrä miksi tää ei toimi
        }
        gameRepository.save(game);
        return "redirect:/games";
    }

    @GetMapping("/games/edit/{id}")
    public String showEditGameForm(@PathVariable Long id, Model model) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid game Id:" + id));
        model.addAttribute("game", game);
        return "editGame";
    }

    @PostMapping("/games/update/{id}")
    public String updateGame(@PathVariable Long id, @ModelAttribute Game game) {
        game.setGameId(id); // ooikee id
        gameRepository.save(game);
        return "redirect:/games";
    }
}
