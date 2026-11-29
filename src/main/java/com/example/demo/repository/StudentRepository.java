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

    // Custom JPQL Query
    @Query("SELECT s FROM Student s WHERE s.age >= :minAge")
    List<Student> findByMinAge(@Param("minAge") int minAge);
}
