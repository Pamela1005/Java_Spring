package com.example.demo.controller;

import com.example.demo.model.AdminUser;
import com.example.demo.repository.AdminUserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AdminUserRepository adminRepo;

    // In-memory active tokens store (thread-safe)
    private static final Map<String, String> ACTIVE_ADMIN_TOKENS = new ConcurrentHashMap<>();

    public AuthController(AdminUserRepository adminRepo) {
        this.adminRepo = adminRepo;
    }

    /**
     * Helper to verify if an incoming token is an active Admin token.
     */
    public static boolean isValidAdminToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            return false;
        }
        return ACTIVE_ADMIN_TOKENS.containsKey(token.trim());
    }

    /**
     * Admin Login endpoint.
     * Request body: { "username": "admin", "password": "admin123" }
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        if (username == null || password == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username and password are required.");
        }

        AdminUser user = adminRepo.findByUsername(username.trim())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid admin username or password."));

        if (!user.getPassword().equals(password.trim())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid admin username or password.");
        }

        // Generate secure session token
        String token = "ADM-" + UUID.randomUUID().toString();
        ACTIVE_ADMIN_TOKENS.put(token, user.getUsername());

        return ResponseEntity.ok(Map.of(
                "success", true,
                "token", token,
                "username", user.getUsername(),
                "fullName", user.getFullName() != null ? user.getFullName() : "Administrator",
                "role", user.getRole(),
                "message", "Admin authentication successful."
        ));
    }

    /**
     * Verify if the current session token is valid.
     */
    @GetMapping("/verify")
    public ResponseEntity<Map<String, Object>> verifyToken(@RequestHeader(value = "X-Admin-Token", required = false) String token) {
        boolean valid = isValidAdminToken(token);
        return ResponseEntity.ok(Map.of(
                "authenticated", valid,
                "role", valid ? "ADMIN" : "GUEST"
        ));
    }

    /**
     * Logout and invalidate admin session.
     */
    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(@RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (token != null) {
            ACTIVE_ADMIN_TOKENS.remove(token.trim());
        }
        return ResponseEntity.ok(Map.of("success", true, "message", "Admin logged out successfully."));
    }
}
