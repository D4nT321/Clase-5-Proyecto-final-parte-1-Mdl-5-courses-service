package com.devsenior.dante.courses_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;
import com.devsenior.dante.courses_service.exception.CourseNotFoundException;
import com.devsenior.dante.courses_service.model.Course;

@Service
public class CourseServiceInMemory implements CourseService {

    private AtomicLong consecutive;

    // atributo para almacenar los cursos
    private List<Course> courses;

    // constructor para inicializar el atributo
    // usamos ArrayList para almacenar los cursos y tener una lista mutable
    public CourseServiceInMemory() {
        courses = new ArrayList<>();
        consecutive = new AtomicLong(1);

    }

    @Override
    public List<Course> getAll() {
        // return new ArrayList<>(courses);
        return courses.stream().toList();
    }

    @Override
    public Course getOneById(Long id) {
        validateId(id); // validate es un metodo mas corto para validar el id

        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException(
                        String.format("El curso don id %d no existe", id)));
    }

    @Override
    public List<Course> getAllThatContainsName(String partialName) {
        if (isBlank(partialName)) {
            return getAll();

        }
        return courses.stream()
                .filter(c -> c.getName().toLowerCase().contains(partialName.toLowerCase())
                        || c.getDescription().toUpperCase().contains(partialName.toUpperCase()))
                .toList();

    }

    @Override
    public Course create(Course course) {
        validateCourse(course);

        // ...

        // Generemos el id
        course.setId(consecutive.getAndIncrement());

        // agregar al curso una lista de cursos
        courses.add(course);
        // retornar el curso creado
        return course;
    }

    @Override
    public Course update(Long id, Course course) {
        validateId(id);
        validateCourse(course);

        var existingCourse = getOneById(id);

        existingCourse.setName(course.getName());
        existingCourse.setCode(course.getCode());
        existingCourse.setDescription(course.getDescription());
        existingCourse.setInitialDate(course.getInitialDate());
        existingCourse.setFinalDate(course.getFinalDate());
        existingCourse.setCredits(course.getCredits());

        return existingCourse;
    }

    @Override
    public void delete(Long id) {
        validateId(id);
        var existingCourse = getOneById(id);
        // eliminar el curso de la lista
        courses.remove(existingCourse);

    }

    // boolean es para ver los datos vacios o nulos
    private boolean isBlank(String data) {
        return data == null || data.isBlank();
    }

    // validaciones
    private void validateId(Long id) {

        // if (id == null) {
        // throw new IllegalArgumentException("El id esta vacio");
        // }

        // if (id < 0) {
        // throw new IllegalArgumentException("El id no puede ser negativo");
        // }

    }

    private void validateCourse(Course course) {

        // if(course == null) {
        // throw new IllegalArgumentException("No fue enviado un curso a guardar");
        // }

        // if(isBlank(course.getName())) {
        // throw new IllegalArgumentException("El nombre del curso es obligatorio");

        // }

        // if(course.getCredits() <= 0) {
        // throw new IllegalArgumentException("Los creditos del curso deben ser mayor a
        // 0");
        // }

        if (course.getInitialDate().isAfter(course.getFinalDate())) {
            throw new IllegalArgumentException("La fecha debe ser anterior a la final");
        }

        // ...
    }

}
