package com.back;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class Demo2510Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo2510Application.class, args);
    }

}
