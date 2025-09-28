package com.iplus.studentManagement.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.iplus.studentManagement.Entity.Course;
import com.iplus.studentManagement.Service.CourseService;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/courses")
public class CourseController {
    
    @Autowired
    private CourseService courseService;
    
    @GetMapping
    public String listCourses(Model model, HttpSession session) {
        
        
        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);
        return "courses";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model, HttpSession session) {
        
        model.addAttribute("course", new Course());
        return "create_course";
    }
    
    @PostMapping
    public String createCourse(@ModelAttribute Course course, HttpSession session) {
        
        
        courseService.saveCourse(course);
        return "redirect:/courses";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, HttpSession session) {
       
        
        Course course = courseService.getCourseById(id).orElse(null);
        if (course == null) {
            return "redirect:/courses";
        }
        
        model.addAttribute("course", course);
        return "edit_course";
    }
    
    @PostMapping("/{id}")
    public String updateCourse(@PathVariable Long id,
                             @ModelAttribute Course course,
                             HttpSession session) {
       
        
        course.setId(id);
        courseService.saveCourse(course);
        return "redirect:/courses";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id, HttpSession session) {
        
        
        courseService.deleteCourse(id);
        return "redirect:/courses";
    }
}