package com.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling                // ← THIS LINE IS MANDATORY
@SpringBootApplication
public class InventorySystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(InventorySystemApplication.class, args);
    }
}