package com.iplus.studentManagement.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.iplus.studentManagement.Entity.Enrollment;
import com.iplus.studentManagement.Entity.Student;
import com.iplus.studentManagement.Repository.EnrollmentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {
    
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private CourseService courseService;
    
    public Enrollment enrollStudent(Enrollment enrollment) {
        if (enrollmentRepository.existsByStudentAndCourse(
            enrollment.getStudent(), enrollment.getCourse())) {
            throw new RuntimeException("Student already enrolled in this course");
        }
        return enrollmentRepository.save(enrollment);
    }
    
    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        Optional<Student> student = studentService.getStudentById(studentId);
        return student.map(enrollmentRepository::findByStudent).orElse(List.of());
    }
    
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }
    
    public void updateGrade(Long enrollmentId, String grade) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment.isPresent()) {
            Enrollment enroll = enrollment.get();
            enroll.setGrade(grade);
            enrollmentRepository.save(enroll);
        }
    }
    
    public void deleteEnrollment(Long id) {
        enrollmentRepository.deleteById(id);
    }
}
