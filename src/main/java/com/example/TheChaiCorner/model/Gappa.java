package com.example.TheChaiCorner.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "gappas")
public class Gappa {
    @Id
    private String id;
    private String text;
    private String Author;
    private String category;
    private String postUserId;
    private Instant createdAt = Instant.now();
    private List<String> likedBy = new ArrayList<>();
    private long comments = 0;
}
