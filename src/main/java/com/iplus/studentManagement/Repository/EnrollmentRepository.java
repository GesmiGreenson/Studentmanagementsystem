package com.iplus.studentManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iplus.studentManagement.Entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
}