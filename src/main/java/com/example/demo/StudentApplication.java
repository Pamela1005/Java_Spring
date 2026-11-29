package com.example.demo;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StudentApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
        System.out.println("==================================================");
        System.out.println(" Student Management Spring + Hibernate API Started!");
        System.out.println(" Base URL:   http://localhost:8080/students");
        System.out.println(" H2 Console: http://localhost:8080/h2-console");
        System.out.println("==================================================");
    }

    @Bean
    public CommandLineRunner initDatabase(StudentRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Student("Alex Vance", "Computer Science", 22));
                repo.save(new Student("Priya Sharma", "Artificial Intelligence", 21));
                repo.save(new Student("Marcus Chen", "Cloud Computing", 23));
                System.out.println(">> Sample students initialized in database successfully!");
            }
        };
    }
}
