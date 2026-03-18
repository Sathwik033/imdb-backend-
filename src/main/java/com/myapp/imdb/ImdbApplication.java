package com.myapp.imdb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

// main class - run this to start the app

@SpringBootApplication
@EntityScan("com.myapp.imdb.model")  // tell spring where to find entities
@EnableJpaRepositories("com.myapp.imdb.repository") // tell spring where repositories are
public class ImdbApplication {

    public static void main(String[] args) {
        System.out.println("App is starting...");
        SpringApplication.run(ImdbApplication.class, args);
        System.out.println("Done! Go to http://localhost:8080");
    }

}
