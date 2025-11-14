package com.example.TheChaiCorner.Repository;

import com.example.TheChaiCorner.model.Gappa;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;


public interface GappaRepository extends MongoRepository<Gappa, String> {
    List<Gappa> findByCategory(String category);
}
