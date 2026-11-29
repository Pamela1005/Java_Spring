package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "full_name", nullable = false, length = 100)
    private String name;

    @Column(name = "email", nullable = false, length = 120)
    private String email;

    @Column(name = "course", nullable = false, length = 100)
    private String course;

    @Column(name = "age", nullable = false)
    private Integer age;

    @Column(name = "gpa", nullable = false)
    private Double gpa;

    @Column(name = "skills", length = 255)
    private String skills;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "github", length = 150)
    private String github;

    @Column(name = "avatar_color", length = 20)
    private String avatarColor;

    public Student() {}

    public Student(String name, String email, String course, Integer age, Double gpa, String skills, String status, String github, String avatarColor) {
        this.name = name;
        this.email = email;
        this.course = course;
        this.age = age;
        this.gpa = gpa;
        this.skills = skills;
        this.status = status;
        this.github = github;
        this.avatarColor = avatarColor;
    }

    // Backwards-compatible constructor
    public Student(String name, String course, Integer age) {
        this(name, name.toLowerCase().replace(" ", ".") + "@university.edu", course, age, 3.8, "Java, Spring Boot", "Active", "https://github.com", "#6366f1");
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Double getGpa() { return gpa; }
    public void setGpa(Double gpa) { this.gpa = gpa; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getGithub() { return github; }
    public void setGithub(String github) { this.github = github; }

    public String getAvatarColor() { return avatarColor; }
    public void setAvatarColor(String avatarColor) { this.avatarColor = avatarColor; }
}
