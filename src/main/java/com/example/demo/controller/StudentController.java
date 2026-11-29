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

    // READ ALL: GET /students
    @GetMapping
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // READ BY ID: GET /students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found with ID: " + id));
    }

    // SEARCH: GET /students/search?course=Computer Science
    @GetMapping("/search")
    public List<Student> searchByCourse(@RequestParam String course) {
        return repo.findByCourseIgnoreCase(course);
    }

    // CREATE: POST /students
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student s) {
        Student savedStudent = repo.save(s);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // UPDATE: PUT /students/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Integer id,
            @RequestBody Student updatedData) {

        Student existing = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found with ID: " + id));

        existing.setName(updatedData.getName());
        existing.setCourse(updatedData.getCourse());
        existing.setAge(updatedData.getAge());

        return ResponseEntity.ok(repo.save(existing));
    }

    // DELETE: DELETE /students/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(@PathVariable Integer id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Student not found with ID: " + id);
        }
        repo.deleteById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("deleted", true);
        response.put("message", "Student with ID " + id + " was deleted successfully.");
        return ResponseEntity.ok(response);
    }
}
