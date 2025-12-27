package com.huynly.movies;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection ="reviews")
@Data
@AllArgsConstructor

public class Review {
    @Id
    private Object Id;
    private String body;
}
