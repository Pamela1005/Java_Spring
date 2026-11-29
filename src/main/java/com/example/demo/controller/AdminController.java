package com.example.demo.controller;

import com.example.demo.repository.AdminUserRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final StudentRepository studentRepo;
    private final AdminUserRepository adminRepo;

    public AdminController(StudentRepository studentRepo, AdminUserRepository adminRepo) {
        this.studentRepo = studentRepo;
        this.adminRepo = adminRepo;
    }

    private void verifyAdmin(String token) {
        if (!AuthController.isValidAdminToken(token)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Access Denied: Valid X-Admin-Token required.");
        }
    }

    /**
     * Admin System Health & Diagnostic Telemetry
     */
    @GetMapping("/system-info")
    public ResponseEntity<Map<String, Object>> getSystemInfo(@RequestHeader(value = "X-Admin-Token", required = false) String token) {
        verifyAdmin(token);

        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        long heapUsed = memoryBean.getHeapMemoryUsage().getUsed() / (1024 * 1024);
        long heapMax = memoryBean.getHeapMemoryUsage().getMax() / (1024 * 1024);

        Map<String, Object> info = new LinkedHashMap<>();
        info.put("status", "ONLINE");
        info.put("framework", "Spring Boot 3.3.5");
        info.put("orm", "Hibernate 6.5.3 (Jakarta JPA)");
        info.put("database", "H2 In-Memory (jdbc:h2:mem:studentdb)");
        info.put("javaVersion", System.getProperty("java.version"));
        info.put("os", System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ")");
        info.put("heapMemoryMB", heapUsed + " MB / " + heapMax + " MB");
        info.put("totalStudents", studentRepo.count());
        info.put("totalAdminAccounts", adminRepo.count());
        info.put("timestamp", new Date());

        return ResponseEntity.ok(info);
    }

    /**
     * Complete REST API Endpoints Registry for Admin Reference
     */
    @GetMapping("/endpoints")
    public ResponseEntity<List<Map<String, Object>>> getEndpointsDirectory(@RequestHeader(value = "X-Admin-Token", required = false) String token) {
        verifyAdmin(token);

        List<Map<String, Object>> endpoints = new ArrayList<>();

        // Public Endpoints
        endpoints.add(Map.of(
                "method", "GET",
                "path", "/",
                "access", "PUBLIC",
                "description", "Visual Web Dashboard and Student Talent Directory"
        ));
        endpoints.add(Map.of(
                "method", "GET",
                "path", "/students",
                "access", "PUBLIC",
                "description", "Retrieve all students (supports optional ?search= parameter)"
        ));
        endpoints.add(Map.of(
                "method", "GET",
                "path", "/students/{id}",
                "access", "PUBLIC",
                "description", "Retrieve a single student record by ID"
        ));
        endpoints.add(Map.of(
                "method", "GET",
                "path", "/students/search?query={q}",
                "access", "PUBLIC",
                "description", "Multi-attribute search across name, major, and skills"
        ));
        endpoints.add(Map.of(
                "method", "GET",
                "path", "/students/stats",
                "access", "PUBLIC",
                "description", "Live aggregate statistics (total enrolled, average GPA, honors count)"
        ));
        endpoints.add(Map.of(
                "method", "GET",
                "path", "/health",
                "access", "PUBLIC",
                "description", "Cloud container liveness and framework health probe"
        ));

        // Admin Auth Endpoints
        endpoints.add(Map.of(
                "method", "POST",
                "path", "/api/auth/login",
                "access", "PUBLIC",
                "description", "Authenticate admin credentials and receive an X-Admin-Token"
        ));
        endpoints.add(Map.of(
                "method", "GET",
                "path", "/api/auth/verify",
                "access", "OPTIONAL_TOKEN",
                "description", "Check if current X-Admin-Token is valid and active"
        ));
        endpoints.add(Map.of(
                "method", "POST",
                "path", "/api/auth/logout",
                "access", "ADMIN_ONLY",
                "description", "Invalidate and terminate the active admin session token"
        ));

        // Admin Mutation Endpoints
        endpoints.add(Map.of(
                "method", "POST",
                "path", "/students",
                "access", "ADMIN_ONLY",
                "header", "X-Admin-Token",
                "description", "Enroll and persist a new student into the database"
        ));
        endpoints.add(Map.of(
                "method", "PUT",
                "path", "/students/{id}",
                "access", "ADMIN_ONLY",
                "header", "X-Admin-Token",
                "description", "Update an existing student record"
        ));
        endpoints.add(Map.of(
                "method", "DELETE",
                "path", "/students/{id}",
                "access", "ADMIN_ONLY",
                "header", "X-Admin-Token",
                "description", "Delete a student record by ID"
        ));
        endpoints.add(Map.of(
                "method", "GET",
                "path", "/api/admin/system-info",
                "access", "ADMIN_ONLY",
                "header", "X-Admin-Token",
                "description", "Retrieve JVM memory, database, and system diagnostics"
        ));
        endpoints.add(Map.of(
                "method", "GET",
                "path", "/api/admin/endpoints",
                "access", "ADMIN_ONLY",
                "header", "X-Admin-Token",
                "description", "Directory of all registered endpoints and access requirements"
        ));

        return ResponseEntity.ok(endpoints);
    }
}
