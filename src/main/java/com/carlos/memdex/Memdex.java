package com.carlos.memdex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Entry point for the memdex in-memory betting exchange. */
@SpringBootApplication
public class Memdex {

    public static void main(String[] args) {
        SpringApplication.run(Memdex.class, args);
    }
}
