package com.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.project.entity.Marks;
import com.project.repository.MarksRepository;

@Service
public class MarksService {

    @Autowired
    private MarksRepository repo;

    public Marks addMarks(Marks marks) {
        return repo.save(marks);
    }

    public List<Marks> getMarksByStudent(Long studentId) {
        return repo.findByStudentId(studentId);
    }
    
    public Marks updateMarks(Long id, Marks newMarks) {
        Marks m = repo.findById(id).orElseThrow();
        m.setScore(newMarks.getScore());
        m.setSubject(newMarks.getSubject());
        return repo.save(m);
    }

    public void deleteMarks(Long id) {
        repo.deleteById(id);
    }
}