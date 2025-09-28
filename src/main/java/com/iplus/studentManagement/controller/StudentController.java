package com.iplus.studentManagement.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.iplus.studentManagement.Entity.Student;
import com.iplus.studentManagement.Service.StudentService;

import jakarta.servlet.http.HttpSession;



@Controller
@RequestMapping("/students")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    @GetMapping
    public String listStudents(Model model, HttpSession session) {
        
        List<Student> students = studentService.getAllStudents();
        model.addAttribute("students", students);
        return "students";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model, HttpSession session) {
        
        model.addAttribute("student", new Student());
        return "create_student";
    }
    
    @PostMapping
    public String createStudent(@ModelAttribute Student student, 
                               HttpSession session, 
                               Model model) {
       
        
        try {
            studentService.saveStudent(student);
            return "redirect:/students";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("student", student);
            return "create_student";
        }
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, HttpSession session) {
        
        
        Student student = studentService.getStudentById(id).orElse(null);
        if (student == null) {
            return "redirect:/students";
        }
        
        model.addAttribute("student", student);
        return "edit_student";
    }
    
    @PostMapping("/{id}")
    public String updateStudent(@PathVariable Long id,
                              @ModelAttribute Student student,
                              HttpSession session) {
        
        
        student.setId(id);
        studentService.saveStudent(student);
        return "redirect:/students";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, HttpSession session) {
       
        
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
}