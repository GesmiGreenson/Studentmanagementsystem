package com.iplus.studentManagement.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.iplus.studentManagement.Entity.Course;
import com.iplus.studentManagement.Repository.CourseRepository;

@Service
public class CourseService {
	 private final CourseRepository courseRepository;
	    public CourseService(CourseRepository courseRepository) {
	        this.courseRepository = courseRepository;
	    }

	    public List<Course> getAllCourses() {
	        return courseRepository.findAll();
	    }

	    public Course saveCourse(Course course) {
	        return courseRepository.save(course);
	    }

	    public void deleteCourse(Long id) {
	        courseRepository.deleteById(id);
	    }
}
