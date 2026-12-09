package com.venkatesh.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.venkatesh.student.management.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}