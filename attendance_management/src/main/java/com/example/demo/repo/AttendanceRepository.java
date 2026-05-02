package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {
}