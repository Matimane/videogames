package com.example.videogames.web;

import com.example.videogames.Repository.*;
import com.example.videogames.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserGameController {

    @Autowired
    private UserGameRepository userGameRepository;

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/collection")
    public String showCollection(Model model) {
        User defaultUser = userRepository.findById(1L).orElse(null);
        model.addAttribute("collection", userGameRepository.findByUser(defaultUser));
        return "collection";
    }

    @GetMapping("/add/{gameId}")
    public String addToCollection(@PathVariable Long gameId) {
        User defaultUser = userRepository.findById(1L).orElse(null);
        Game game = gameRepository.findById(gameId).orElse(null);
        if (game != null && defaultUser != null) {
            userGameRepository.save(new UserGame(defaultUser, game, "WISHED"));
        }
        return "redirect:/collection";
    }

    @PostMapping("/collection/remove")
    public String removeFromCollection(@RequestParam Long userGameId) {
        userGameRepository.deleteById(userGameId);
        return "redirect:/collection";
    }

    // Omistus status
    @PostMapping("/collection/setStatus")
    public String setStatus(@RequestParam Long userGameId, @RequestParam String status) {
        UserGame userGame = userGameRepository.findById(userGameId).orElse(null);
        if (userGame != null && (status.equals("OWNED") || status.equals("WISHED"))) {
            userGame.setOwningStatus(status);
            userGameRepository.save(userGame);
        }
        return "redirect:/collection";
    }
}
