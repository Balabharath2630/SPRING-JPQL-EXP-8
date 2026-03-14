package com.klu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.klu.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

    // Query Method
    List<Student> findByCourse(String course);

    // JPQL Query
    @Query("SELECT s FROM Student s WHERE s.marks > ?1")
    List<Student> findStudentsWithMarksGreaterThan(int marks);

}
