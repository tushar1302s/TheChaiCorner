package com.example.TheChaiCorner.Repository;

import com.example.TheChaiCorner.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
        Optional<User> findByEmail(String email);
}
