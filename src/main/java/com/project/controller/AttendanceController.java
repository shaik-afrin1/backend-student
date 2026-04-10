package com.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.project.entity.Attendance;
import com.project.entity.User;
import com.project.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {

    @Autowired
    private AttendanceService service;

    @PostMapping
    public Attendance add(@RequestBody Attendance att) {

        User student = new User();
        student.setId(att.getStudent().getId());

        att.setStudent(student);

        return service.addAttendance(att);
    }

    @GetMapping("/{studentId}")
    public List<Attendance> get(@PathVariable Long studentId) {
        return service.getByStudent(studentId);
    }
}