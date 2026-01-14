package com.systeminformation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.systeminformation.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
