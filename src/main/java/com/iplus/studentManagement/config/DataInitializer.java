package com.iplus.studentManagement.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.iplus.studentManagement.Entity.User;
import com.iplus.studentManagement.Service.UserService;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserService userService;
    
    @Override
    public void run(String... args) throws Exception {
        
        if (userService.getUserByUsername("admin").isEmpty()) {
            User admin = new User("admin", "admin123", "ROLE_ADMIN");
            userService.registerUser(admin);
            System.out.println("Admin user created: admin/admin123");
        }
        
        // Create student user if not exists
        if (userService.getUserByUsername("student").isEmpty()) {
            User student = new User("student", "student123", "ROLE_STUDENT");
            userService.registerUser(student);
            System.out.println("Student user created: student/student123");
        }
    }
}