package com.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.project.entity.User;

import com.project.entity.Marks;
import com.project.service.MarksService;

@RestController
@RequestMapping("/api/marks")
@CrossOrigin(origins = "*")
public class MarksController {

    @Autowired
    private MarksService service;

    @PostMapping
    public Marks addMarks(@RequestBody Marks marks) {

        // 🔥 manually fix student mapping
        Long studentId = marks.getStudent().getId();

        com.project.entity.User student = new com.project.entity.User();
        student.setId(studentId);

        marks.setStudent(student);

        return service.addMarks(marks);
    }

    @GetMapping("/{studentId}")
    public List<Marks> getMarks(@PathVariable Long studentId) {
        return service.getMarksByStudent(studentId);
    }
    
    @PutMapping("/{id}")
    public Marks update(@PathVariable Long id, @RequestBody Marks marks) {
        return service.updateMarks(id, marks);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteMarks(id);
        return "Deleted";
    }
}