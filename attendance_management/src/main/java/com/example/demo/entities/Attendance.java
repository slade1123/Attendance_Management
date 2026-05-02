package com.example.demo.entities;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Attendance {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;

private Integer studentId;
private Integer courseId;

private boolean present;

private LocalDate date = LocalDate.now();


public Attendance() {
}


public Attendance(Integer studentId, Integer courseId, boolean present) {
    this.studentId = studentId;
    this.courseId = courseId;
    this.present = present;
    this.date = LocalDate.now();
}

// getters and setters

public Integer getId() {
    return id;
}

public void setId(Integer id) {
    this.id = id;
}

public Integer getStudentId() {
    return studentId;
}

public void setStudentId(Integer studentId) {
    this.studentId = studentId;
}

public Integer getCourseId() {
    return courseId;
}

public void setCourseId(Integer courseId) {
    this.courseId = courseId;
}

public boolean isPresent() {
    return present;
}

public void setPresent(boolean present) {
    this.present = present;
}

public LocalDate getDate() {
    return date;
}

public void setDate(LocalDate date) {
    this.date = date;
}

}
