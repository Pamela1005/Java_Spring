package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    // Derived Query: Hibernate automatically generates the SQL query
    List<Student> findByCourseIgnoreCase(String course);

    // Search by student name
    List<Student> findByNameContainingIgnoreCase(String name);

    // Search by skill tag
    List<Student> findBySkillsContainingIgnoreCase(String skill);

    // Filter by minimum GPA
    List<Student> findByGpaGreaterThanEqual(Double gpa);

    // Filter by academic status
    List<Student> findByStatusIgnoreCase(String status);

    // Custom JPQL Query for advanced search
    @Query("SELECT s FROM Student s WHERE " +
           "LOWER(s.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.course) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(s.skills) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Student> searchStudents(@Param("query") String query);
}
