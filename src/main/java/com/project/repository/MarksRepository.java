package com.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.entity.Marks;
import java.util.List;

public interface MarksRepository extends JpaRepository<Marks, Long> {
    List<Marks> findByStudentId(Long studentId);
}