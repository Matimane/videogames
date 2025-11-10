package com.example.videogames;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.videogames.Repository.GameRepository;
import com.example.videogames.Repository.UserGameRepository;
import com.example.videogames.Repository.UserRepository;
import com.example.videogames.domain.Game;
import com.example.videogames.domain.User;
import com.example.videogames.domain.UserGame;

@SpringBootApplication
public class VideogamesApplication {

    public static void main(String[] args) {
        SpringApplication.run(VideogamesApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(GameRepository gameRepository, UserRepository userRepository, UserGameRepository userGameRepository) {
        return (args) -> {

            Game eldenRing = new Game("Elden Ring", "RPG", "PC, PS5, Xbox", 2022, 9.7);
            Game hollowKnight = new Game("Hollow Knight", "Metroidvania", "PC, Switch", 2017, 9.0);
            Game outerWilds = new Game("Outer Wilds", "Adventure", "PC, PS4, Xbox", 2019, 8.8);
            Game Rivals = new Game("Marvel Rivals", "Fighting", "PC", 2023, 7.5);
            Game growtopia = new Game("Growtopia", "Sandbox", "PC, Mobile", 2013, 7.0);
            Game valorant = new Game("Valorant", "Shooter", "PC", 2020, 8.7);
            Game CR = new Game("Clash Royale", "Strategy", "Mobile", 2016, 8.2);
            Game ror2 = new Game("Risk of Rain 2", "Roguelike", "PC, PS4, Xbox", 2020, 8.9);
            Game noita = new Game("Noita", "Roguelike", "PC", 2019, 8.6);
            Game terraria = new Game("Terraria", "Sandbox", "PC, Mobile, Switch", 2011, 9.1);
            Game valheim = new Game("Valheim", "Survival", "PC", 2021, 8.8);

            gameRepository.save(eldenRing);
            gameRepository.save(hollowKnight);
            gameRepository.save(outerWilds);
            gameRepository.save(Rivals);
            gameRepository.save(growtopia);
            gameRepository.save(valorant);
            gameRepository.save(CR);
            gameRepository.save(ror2);
            gameRepository.save(noita);
            gameRepository.save(terraria);
            gameRepository.save(valheim);

            var encoder = new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();

            User user = new User("user", encoder.encode("user"), "USER");
            User admin = new User("admin", encoder.encode("admin"), "ADMIN");
            userRepository.save(user);
            userRepository.save(admin);

            userGameRepository.save(new UserGame(user, eldenRing, "WISHED"));
            userGameRepository.save(new UserGame(user, hollowKnight, "OWNED"));
            userGameRepository.save(new UserGame(user, outerWilds, "WISHED"));
            userGameRepository.save(new UserGame(user, valorant, "WISHED"));
            userGameRepository.save(new UserGame(user, terraria, "OWNED"));
        };
    }
}
