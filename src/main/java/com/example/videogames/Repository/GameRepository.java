package com.example.videogames.Repository;

import java.util.List;
import org.springframework.data.repository.CrudRepository;
import com.example.videogames.domain.Game;

public interface GameRepository extends CrudRepository<Game, Long> {
    List<Game> findByTitle(String title);
    List<Game> findByGenre(String genre);
}
