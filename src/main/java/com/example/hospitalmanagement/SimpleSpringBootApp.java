package com.example.hospitalmanagement;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@RestController
public class SimpleSpringBootApp {
    public static void main(String[] args) {
        SpringApplication.run(SimpleSpringBootApp.class, args);
    }
    @GetMapping
    public String hello(){
        return "Hello World!";
    }

}
