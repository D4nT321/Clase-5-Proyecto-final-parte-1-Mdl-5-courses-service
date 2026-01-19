package com.devsenior.dante.courses_service.service;

import java.util.List;

import com.devsenior.dante.courses_service.model.Course;

//este servicio es el que necesita controller para poder hacer todas las operaciones
//por eso la importancia de llevar este orden


// JAVADOC
/**
 * Clase de logica de negocio para cursos para gestionar cursos.
 * @author Dante
 */
public interface CourseService {

    /**
     * Obtiene todos los cursos.
     * Listar los cursos existentes en el sistema.
     *
     * @return Todos los cursos existentes.En caso que no haya ningun curso, devuelve una lista vacia.
     */

    List<Course> getAll();

    /**
     * Consulta el curso que tenga asignado en el id dado.
     * @param id El identificador del curso a consultar.
     * @return La informacion del curso que tiene el id dado.
     * @throws IlegalArgumentException Si el id es nulo o menor a cero.
     * @throws CourseNotFoundException Si no encuentra el id en los cursos del sistema. 
     * 
     */

    Course getOneById(Long id);

    List<Course> getAllThatContainsName(String partialName);

    Course create(Course course);

    Course update(Long id, Course course);

    void delete(Long id); 

    

}
