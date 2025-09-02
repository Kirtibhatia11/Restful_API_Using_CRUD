package com.springboot.project.LearningRestAPIs.repository;

import com.springboot.project.LearningRestAPIs.dto.StudentDto;
import com.springboot.project.LearningRestAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
