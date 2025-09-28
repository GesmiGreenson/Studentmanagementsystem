package com.iplus.studentManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.iplus.studentManagement.Entity.User;
import com.iplus.studentManagement.Service.UserService;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;


@Controller
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/")
    public String showIndex() {
        return "index";
    }
    
    @GetMapping("/login")
    public String showLogin(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", error);
        }
        return "login";
    }
    
    @GetMapping("/signup")
    public String showSignup() {
        return "signup";
    }
    
    // FIX: Your form posts to /register, not /signup
    @PostMapping("/register")
    public String register(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String role,
                          Model model) {
        try {
            User user = new User(username, password, role);
            userService.registerUser(user);
            model.addAttribute("success", "Registration successful! Please login.");
            return "login"; // Return to login page with success message
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "signup";
        }
    }
 
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}