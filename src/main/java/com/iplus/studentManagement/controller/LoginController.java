package com.iplus.studentManagement.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.iplus.studentManagement.Entity.Student;

import com.iplus.studentManagement.Service.StudentService;


@Controller
public class LoginController {

    @Autowired
    private StudentService studentService;

    // Show login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";  // login.html
    }

    // Handle login form
    @PostMapping("/login")
    public ModelAndView login(@RequestParam("username") String email,
                              @RequestParam("password") String password) {

        ModelAndView mav = new ModelAndView();

        Optional<Student> studentOpt = studentService.findByEmail(email);

        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();

            if (student.getPassword().equals(password)) {
                mav.setViewName("home"); // make sure home.html exists
            } else {
                mav.addObject("error", "Invalid credentials");
                mav.setViewName("login");
            }
        } else {
            mav.setViewName("redirect:/register");
        }

        return mav;
    }
}