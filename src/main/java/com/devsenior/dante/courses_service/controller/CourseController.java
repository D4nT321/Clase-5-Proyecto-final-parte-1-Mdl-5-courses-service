package com.devsenior.dante.courses_service.controller;

import org.springframework.web.bind.annotation.RestController;

import com.devsenior.dante.courses_service.model.Course;
import com.devsenior.dante.courses_service.service.CourseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.MediaType;



// DRY - Don't Repeat Yourself - NO repita sU código
@Tag(name = "Cursos", description = "API para gestionar cursos academicos")
@RestController
@RequestMapping("/api/cursos") //Esto me ayuda a no repetir tanto codigo
public class CourseController {
    
    //esto llama al courseService para iniciar los servicios
    private CourseService courseService;

    //Constructor para poder inicializar el llamado de los servicios
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    
    @Operation(summary = "Listar todos los cursos", description = "Retorna la informacionde los curosos habilidados en el sistema")
    @ApiResponse(responseCode = "200", description = "Lista de cursos encontrados de manera exitosa")
    @ApiResponse(responseCode = "205", description = "No hay cursos disponibles actualmente", content = @Content())
    @ApiResponse(responseCode = "404", description = "No hay cursos", content = @Content())
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAll();
    }

    @Operation(summary = "Buscar curso por id", description = "Consultar la informacion de un curso con id dado")
    @ApiResponse(responseCode = "200", description = "Curso encontrado de manera exitosa")
    @ApiResponse(responseCode = "500", description = "El curso no fue encontrado", content = @Content())
    @GetMapping(value = "/{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getOneById(id);
    }

    @GetMapping("/buscar")
    public List<Course> getCourseContainsText(@RequestParam (value = "nombre") String name) {
        return courseService.getAllThatContainsName(name);
    }

    @Operation(summary = "Crear un nuevo usuario")
    @PostMapping
    public Course createCourse(
        @RequestBody(description = "Datos del nuevo curso a crear", required = true, // este es de swagger RequesBody
            content = @Content(schema = @Schema(implementation = Course.class))) 
            @org.springframework.web.bind.annotation.RequestBody // este es de spring boot RequesBody

            @Valid Course course) {
       return courseService.create(course);
    }

    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable
        @Min(value = 1, message = "El id debe ser mayor a 1") 
        Long id,
        @RequestBody(description = "Datos del nuevo curso a crear", required = true, // este es de swagger RequesBody

            content = @Content(schema = @Schema(implementation = Course.class)))
        @org.springframework.web.bind.annotation.RequestBody // este es de spring boot RequesBody


        @Valid Course course) {
        return courseService.update(id, course);
    }
    
    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
    courseService.delete(id);
        
    }
    

}
