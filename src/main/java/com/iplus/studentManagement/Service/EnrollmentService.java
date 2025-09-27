package com.iplus.studentManagement.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.iplus.studentManagement.Entity.Enrollment;
import com.iplus.studentManagement.Repository.EnrollmentRepository;

@Service
public class EnrollmentService {
	 private final EnrollmentRepository enrollmentRepository;
	    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
	        this.enrollmentRepository = enrollmentRepository;
	    }

	    public List<Enrollment> getAllEnrollments() {
	        return enrollmentRepository.findAll();
	    }

	    public Enrollment saveEnrollment(Enrollment enrollment) {
	        return enrollmentRepository.save(enrollment);
	    }

	    public void deleteEnrollment(Long id) {
	        enrollmentRepository.deleteById(id);
	    }
}
