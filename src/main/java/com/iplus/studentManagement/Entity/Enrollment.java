package com.iplus.studentManagement.Entity;

import jakarta.persistence.*;

@Entity
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Student student;

    @ManyToOne
    private Course course;

    private String grade; // A, B, C, D, F

    // No-args constructor
    public Enrollment() {
    }

    // All-args constructor
    public Enrollment(Long id, Student student, Course course, String grade) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    @Override
    public String toString() {
        return "Enrollment [id=" + id + ", student=" + student + ", course=" + course + ", grade=" + grade + "]";
    }
}
