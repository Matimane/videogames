package com.example.videogames.Repository;

import java.util.Optional;
import org.springframework.data.repository.CrudRepository;
import com.example.videogames.domain.User;

public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
