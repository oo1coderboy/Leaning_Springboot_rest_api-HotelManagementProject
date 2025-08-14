package com.coderboy.StudentManagementSystem.repository;

import com.coderboy.StudentManagementSystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    public List<Student> save(Student student) ;

    List<Student> findAll();

    String findById(Long id);

    void deleteById(Long id);
}
