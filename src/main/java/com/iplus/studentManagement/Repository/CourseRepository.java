package com.iplus.studentManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iplus.studentManagement.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}