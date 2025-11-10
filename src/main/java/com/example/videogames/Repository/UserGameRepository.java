package com.example.videogames.Repository;

import java.util.List;
import org.springframework.data.repository.CrudRepository;
import com.example.videogames.domain.User;
import com.example.videogames.domain.UserGame;

public interface UserGameRepository extends CrudRepository<UserGame, Long> {
    List<UserGame> findByUser(User user);
}
