package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entities.Attendance;
import com.example.demo.repo.AttendanceRepository;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceRepository repo;

    public AttendanceController(AttendanceRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Attendance markAttendance(@RequestBody Attendance attendance) {
        return repo.save(attendance);
    }

    @GetMapping
    public List<Attendance> getAllAttendance() {
        return repo.findAll();
    }
}