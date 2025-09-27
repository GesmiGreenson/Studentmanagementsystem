package com.iplus.studentManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.iplus.studentManagement.Entity.Student;
import com.iplus.studentManagement.Service.StudentService;

@Controller
public class RegisterController {

    @Autowired
    private StudentService studentService;

    // Show signup page
    @GetMapping("/register")
    public String showRegisterPage() {
        return "signup";  // signup.html
    }

    // Handle signup form
    @PostMapping("/register")
    public ModelAndView register(@RequestParam("username") String email,
                                 @RequestParam("password") String password) {

        ModelAndView mav = new ModelAndView();

        // If student already exists
        if (studentService.findByEmail(email).isPresent()) {
            mav.addObject("error", "User already exists!");
            mav.setViewName("signup"); // reload signup.html
            return mav;
        }

        // Save new student
        Student student = new Student();
        student.setEmail(email);   // treat "username" field as email
        student.setPassword(password);
        studentService.saveStudent(student);

        // Redirect to login after successful signup
        mav.setViewName("redirect:/login");
        return mav;
    }
}