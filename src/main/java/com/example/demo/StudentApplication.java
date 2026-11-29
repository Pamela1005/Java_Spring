package com.example.demo;

import com.example.demo.model.AdminUser;
import com.example.demo.model.Student;
import com.example.demo.repository.AdminUserRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class StudentApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
        System.out.println("==================================================");
        System.out.println(" Student Management Spring + Hibernate API Started!");
        System.out.println(" Dashboard:  http://localhost:8080/");
        System.out.println(" Students:   http://localhost:8080/students");
        System.out.println(" H2 Console: http://localhost:8080/h2-console");
        System.out.println(" Admin Login: admin / admin123");
        System.out.println("==================================================");
    }

    @Bean
    public CommandLineRunner initDatabase(StudentRepository repo, AdminUserRepository adminRepo) {
        return args -> {
            // Seed Default Admin User
            if (!adminRepo.existsByUsername("admin")) {
                adminRepo.save(new AdminUser("admin", "admin123", "ADMIN", "System Administrator"));
                System.out.println(">> Seeded Admin User (username: 'admin', password: 'admin123') successfully!");
            }

            // Seed Student Profiles
            if (repo.count() == 0) {
                List<Student> initialStudents = List.of(
                    new Student(
                        "Alex Vance",
                        "alex.vance@mit.edu",
                        "Artificial Intelligence",
                        22,
                        9.75,
                        "PyTorch, LLMs, Computer Vision, Python, Java",
                        "Honor Roll",
                        "https://github.com/alexvance",
                        "#6366f1"
                    ),
                    new Student(
                        "Priya Sharma",
                        "priya.sharma@stanford.edu",
                        "Full-Stack Engineering",
                        21,
                        9.60,
                        "Java, Spring Boot, React, TypeScript, Docker",
                        "Interning at Google",
                        "https://github.com/priyasharma",
                        "#ec4899"
                    ),
                    new Student(
                        "Marcus Chen",
                        "marcus.chen@berkeley.edu",
                        "Cloud & Distributed Systems",
                        23,
                        9.35,
                        "Kubernetes, AWS, Go, Microservices, Terraform",
                        "Active",
                        "https://github.com/marcuschen",
                        "#3b82f6"
                    ),
                    new Student(
                        "Elena Rostova",
                        "elena.rostova@oxford.ac.uk",
                        "Cybersecurity & Cryptography",
                        22,
                        9.90,
                        "Ethical Hacking, Cryptography, Rust, Network Security",
                        "Research Fellow",
                        "https://github.com/elenarostova",
                        "#10b981"
                    ),
                    new Student(
                        "David Okafor",
                        "david.okafor@harvard.edu",
                        "Data Science & Analytics",
                        24,
                        8.80,
                        "SQL, Spark, Python, Tableau, Machine Learning",
                        "Active",
                        "https://github.com/davidokafor",
                        "#f59e0b"
                    ),
                    new Student(
                        "Aria Takahashi",
                        "aria.takahashi@u-tokyo.ac.jp",
                        "Quantum Computing",
                        21,
                        9.70,
                        "Qiskit, Quantum Algorithms, Linear Algebra, C++",
                        "Honor Roll",
                        "https://github.com/ariatakahashi",
                        "#8b5cf6"
                    ),
                    new Student(
                        "Sophia Martinez",
                        "sophia.martinez@cmu.edu",
                        "Robotics & Embedded Systems",
                        23,
                        9.20,
                        "ROS 2, C++, Embedded C, Computer Vision, RTOS",
                        "Interning at Tesla",
                        "https://github.com/sophiamartinez",
                        "#14b8a6"
                    ),
                    new Student(
                        "Lucas Becker",
                        "lucas.becker@tum.de",
                        "High-Performance Computing",
                        25,
                        9.30,
                        "CUDA, GPU Acceleration, OpenMP, MPI, C++20",
                        "Active",
                        "https://github.com/lucasbecker",
                        "#ef4444"
                    ),
                    new Student(
                        "Ananya Patel",
                        "ananya.patel@cam.ac.uk",
                        "Bioinformatics & Computational Biology",
                        22,
                        9.85,
                        "Genomics, Biopython, R, Deep Learning, Statistics",
                        "Research Fellow",
                        "https://github.com/ananyapatel",
                        "#d946ef"
                    ),
                    new Student(
                        "Liam O'Connor",
                        "liam.oconnor@tcd.ie",
                        "FinTech & Blockchain Engineering",
                        23,
                        8.95,
                        "Solidity, Ethereum, Smart Contracts, Go, Java",
                        "Active",
                        "https://github.com/liamoconnor",
                        "#f97316"
                    )
                );

                repo.saveAll(initialStudents);
                System.out.println(">> Seeded " + initialStudents.size() + " rich student profiles into database successfully!");
            }
        };
    }
}
