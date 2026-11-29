package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    /**
     * Helper to verify admin permissions before allowing data mutation.
     */
    private void verifyAdminAccess(String token) {
        if (!AuthController.isValidAdminToken(token)) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Access Denied: Admin privileges required to modify data. Please login with admin credentials."
            );
        }
    }

    // READ ALL: GET /students (Public Access)
    @GetMapping
    public List<Student> getAllStudents(@RequestParam(required = false) String search) {
        if (search != null && !search.trim().isEmpty()) {
            return repo.searchStudents(search.trim());
        }
        return repo.findAll();
    }

    // READ BY ID: GET /students/{id} (Public Access)
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found with ID: " + id));
    }

    // SEARCH: GET /students/search?query=AI (Public Access)
    @GetMapping("/search")
    public List<Student> searchStudents(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String course) {
        if (query != null && !query.trim().isEmpty()) {
            return repo.searchStudents(query.trim());
        }
        if (course != null && !course.trim().isEmpty()) {
            return repo.findByCourseIgnoreCase(course.trim());
        }
        return repo.findAll();
    }

    // LIVE STATS: GET /students/stats (Public Access)
    @GetMapping("/stats")
    public Map<String, Object> getStudentStats() {
        List<Student> all = repo.findAll();
        double avgGpa = all.stream()
                .mapToDouble(s -> s.getGpa() != null ? s.getGpa() : 0.0)
                .average()
                .orElse(0.0);

        long honorsCount = all.stream()
                .filter(s -> s.getGpa() != null && s.getGpa() >= 9.0)
                .count();

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", all.size());
        stats.put("averageGpa", Math.round(avgGpa * 100.0) / 100.0);
        stats.put("honorsCount", honorsCount);
        return stats;
    }

    // CREATE: POST /students (ADMIN ONLY)
    @PostMapping
    public ResponseEntity<Student> createStudent(
            @RequestHeader(value = "X-Admin-Token", required = false) String adminToken,
            @RequestBody Student s) {

        verifyAdminAccess(adminToken);

        if (s.getEmail() == null || s.getEmail().isEmpty()) {
            s.setEmail(s.getName().toLowerCase().replace(" ", ".") + "@university.edu");
        }
        if (s.getAvatarColor() == null || s.getAvatarColor().isEmpty()) {
            String[] colors = {"#6366f1", "#ec4899", "#3b82f6", "#10b981", "#f59e0b", "#8b5cf6"};
            s.setAvatarColor(colors[(int) (Math.random() * colors.length)]);
        }
        if (s.getStatus() == null || s.getStatus().isEmpty()) {
            s.setStatus("Active");
        }
        if (s.getGpa() == null) {
            s.setGpa(8.50);
        }
        Student saved = repo.save(s);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // UPDATE: PUT /students/{id} (ADMIN ONLY)
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @RequestHeader(value = "X-Admin-Token", required = false) String adminToken,
            @PathVariable Integer id,
            @RequestBody Student updated) {

        verifyAdminAccess(adminToken);

        Student existing = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found with ID: " + id));

        if (updated.getName() != null) existing.setName(updated.getName());
        if (updated.getEmail() != null) existing.setEmail(updated.getEmail());
        if (updated.getCourse() != null) existing.setCourse(updated.getCourse());
        if (updated.getAge() != null) existing.setAge(updated.getAge());
        if (updated.getGpa() != null) existing.setGpa(updated.getGpa());
        if (updated.getSkills() != null) existing.setSkills(updated.getSkills());
        if (updated.getStatus() != null) existing.setStatus(updated.getStatus());
        if (updated.getGithub() != null) existing.setGithub(updated.getGithub());

        return ResponseEntity.ok(repo.save(existing));
    }

    // DELETE: DELETE /students/{id} (ADMIN ONLY)
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(
            @RequestHeader(value = "X-Admin-Token", required = false) String adminToken,
            @PathVariable Integer id) {

        verifyAdminAccess(adminToken);

        if (!repo.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Student not found with ID: " + id);
        }
        repo.deleteById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("deleted", true);
        response.put("message", "Student with ID " + id + " was deleted successfully by Admin.");
        return ResponseEntity.ok(response);
    }
}
