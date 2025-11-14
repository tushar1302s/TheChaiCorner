package com.example.TheChaiCorner.Repository;

import com.example.TheChaiCorner.model.Comment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CommentRepository extends MongoRepository<Comment, String> {
    List<Comment> findByGappaId(String gappaId);
}
