package com.devsenior.dante.courses_service.controller;

import org.springframework.web.bind.annotation.RestController;

import com.devsenior.dante.courses_service.model.Course;
import com.devsenior.dante.courses_service.service.CourseService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



// DRY - Don't Repeat Yourself - NO repita sU código 
@RestController
@RequestMapping("/api/courses") //Esto me ayuda a no repetir tanto codigo
public class CourseController {
    
    //esto llama al courseService para iniciar los servicios
    private CourseService courseService;

    //Constructor para poder inicializar el llamado de los servicios
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAll();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getOneById(id);
    }

    @GetMapping("/buscar")
    public List<Course> getCourseContainsText(@RequestParam ("nombre") String name) {
        return courseService.getAllThatContainsName(name);
    }

    @PostMapping
    public Course createCourse(@RequestBody Course course) {
       return courseService.create(course);
    }

    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {
        return courseService.update(id, course);
    }
    
    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
    courseService.delete(id);
        
    }
    

}
