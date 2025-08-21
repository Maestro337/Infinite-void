package com.example.voidnew;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.UUID;

@SpringBootApplication
public class Void2Application implements CommandLineRunner {

    @Autowired
    private CheckingComponents checkingComponents;

    public static void main(String[] args) {
        SpringApplication.run(Void2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== ПРОВЕРКА КОМПЛЕКТУЮЩИХ ===");
        checkingComponents.checkHardware();
    }
}
