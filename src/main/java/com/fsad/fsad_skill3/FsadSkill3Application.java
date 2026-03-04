package com.fsad.fsad_skill3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.fsad.fsad_skill3.entity.Product;
import com.fsad.fsad_skill3.repository.ProductRepository;

@SpringBootApplication
public class FsadSkill3Application {

    public static void main(String[] args) {
        SpringApplication.run(FsadSkill3Application.class, args);
    }

    @Bean
    CommandLineRunner runner(ProductRepository repo) {
        return args -> {

            repo.save(new Product("Laptop",899.99,15,"Electronics"));
            repo.save(new Product("Mouse",25.50,50,"Electronics"));
            repo.save(new Product("Keyboard",45.00,30,"Electronics"));
            repo.save(new Product("Monitor",299.99,20,"Electronics"));
            repo.save(new Product("Desk Chair",150.00,0,"Furniture"));
            repo.save(new Product("Desk Lamp",35.75,25,"Furniture"));
            repo.save(new Product("Notebook",5.99,100,"Stationery"));
            repo.save(new Product("Pen Set",12.50,75,"Stationery"));

            repo.findAll().forEach(System.out::println);

        };
    }
}