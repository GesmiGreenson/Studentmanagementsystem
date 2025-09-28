package com.iplus.studentManagement.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.iplus.studentManagement.Entity.Course;
import com.iplus.studentManagement.Entity.Enrollment;
import com.iplus.studentManagement.Entity.Student;
import com.iplus.studentManagement.Service.CourseService;
import com.iplus.studentManagement.Service.EnrollmentService;
import com.iplus.studentManagement.Service.StudentService;

import jakarta.servlet.http.HttpSession;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/enrollments")
public class EnrollmentController {
    
    @Autowired
    private EnrollmentService enrollmentService;
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private CourseService courseService;
    
    @GetMapping
    public String listEnrollments(Model model, HttpSession session) {
        
        
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
        model.addAttribute("enrollments", enrollments);
        return "enrollments";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model, HttpSession session) {
      
        
        List<Student> students = studentService.getAllStudents();
        List<Course> courses = courseService.getAllCourses();
        
        model.addAttribute("enrollment", new Enrollment());
        model.addAttribute("students", students);
        model.addAttribute("courses", courses);
        return "create_enrollment";
    }
    
    @PostMapping
    public String createEnrollment(@RequestParam Long studentId,
                                 @RequestParam Long courseId,
                                 @RequestParam String grade,
                                 HttpSession session,
                                 Model model) {
       
        try {
            Optional<Student> student = studentService.getStudentById(studentId);
            Optional<Course> course = courseService.getCourseById(courseId);
            
            if (student.isPresent() && course.isPresent()) {
                Enrollment enrollment = new Enrollment(student.get(), course.get(), grade);
                enrollmentService.enrollStudent(enrollment);
                return "redirect:/enrollments";
            } else {
                model.addAttribute("error", "Invalid student or course");
                return showCreateForm(model, session);
            }
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return showCreateForm(model, session);
        }
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, HttpSession session) {
        
        
        Enrollment enrollment = enrollmentService.getAllEnrollments().stream()
            .filter(e -> e.getId().equals(id))
            .findFirst()
            .orElse(null);
            
        if (enrollment == null) {
            return "redirect:/enrollments";
        }
        
        List<Student> students = studentService.getAllStudents();
        List<Course> courses = courseService.getAllCourses();
        
        model.addAttribute("enrollment", enrollment);
        model.addAttribute("students", students);
        model.addAttribute("courses", courses);
        return "edit_enrollment";
    }
    
    @PostMapping("/update/{id}")
    public String updateEnrollment(@PathVariable Long id,
                                 @RequestParam Long studentId,
                                 @RequestParam Long courseId,
                                 @RequestParam String grade,
                                 HttpSession session) {
        
        
        enrollmentService.updateGrade(id, grade);
        return "redirect:/enrollments";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteEnrollment(@PathVariable Long id, HttpSession session) {
       
        enrollmentService.deleteEnrollment(id);
        return "redirect:/enrollments";
    }
    
    @GetMapping("/{id}")
    public String viewEnrollment(@PathVariable Long id, Model model, HttpSession session) {
        
        Enrollment enrollment = enrollmentService.getAllEnrollments().stream()
            .filter(e -> e.getId().equals(id))
            .findFirst()
            .orElse(null);
            
        if (enrollment == null) {
            return "redirect:/enrollments";
        }
        
        model.addAttribute("enrollment", enrollment);
        return "enrollment_details";
    }
}