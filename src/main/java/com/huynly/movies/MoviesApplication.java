package com.huynly.movies;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class MoviesApplication {

    // Inject the value from .env
    @Value("${MONGO_URI:Not Set}")
    private String mongoUri;

    public static void main(String[] args) {
        SpringApplication.run(MoviesApplication.class, args);
    }

    @GetMapping("/")
    public String hello() {
        // Return the URI or a message
        return "Mongo URI from .env: " + mongoUri;
    }
}
