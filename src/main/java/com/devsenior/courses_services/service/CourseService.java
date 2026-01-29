package com.devsenior.courses_services.service;

import java.util.List;

import com.devsenior.courses_services.model.Course;

//JAVADOC
/**
 * Clase de logic de negocio para gestionar cursos.
 */
public interface CourseService {

    /**
     * Lista los cursos existentes en el sistema.
     * 
     * @return Todos los cursos existentes, en caso que no haya ningun curso, devuelve una lista vacia.
     */
    List<Course> getAll();

    /**
     * Consulta el curso que tenga asignado el id dado.
     * 
     * @param id El identificador del curso a busca.
     * @return La información del curso que tiene el id dado.
     * @throws IllegalArgumentException si el id es nulo o menor a 0.
     * @throws CourseNotFoundException si no encuentra el id en los cursos del sistema.
     */

    Course getOneById(Long id);

    List<Course> getAllThatContainName(String partialName);

    Course create(Course course);

    Course update(Long id, Course course);

    void delete(Long id);

}
