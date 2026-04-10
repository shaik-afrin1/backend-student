package com.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.project.entity.Attendance;
import com.project.repository.AttendanceRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository repo;

    public Attendance addAttendance(Attendance att) {
        return repo.save(att);
    }

    public List<Attendance> getByStudent(Long studentId) {
        return repo.findByStudentId(studentId);
    }
}