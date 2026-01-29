package com.devsenior.courses_services.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.devsenior.courses_services.Exception.CourseNotFoundException;
import com.devsenior.courses_services.model.Course;

@Service
public class CourseServiceInMemory implements CourseService {
    private AtomicLong consecutive;
    private List<Course> courses;

    public CourseServiceInMemory() {
        courses = new ArrayList<>();
        consecutive = new AtomicLong(1);
    }

    @Override
    public List<Course> getAll() {
        return new ArrayList<Course>(courses);
    }

    @Override
    public Course getOneById(Long id) {
        validateId(id);
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new CourseNotFoundException(
                    String.format("El curso con Id '%d' no existe!", id)));
    }

    @Override
    public List<Course> getAllThatContainName(String partialName) {
        if (isBlank(partialName)) {
            return getAll();
        }
        return courses.stream()
        .filter(c -> c.getName().toLowerCase().contains(partialName.toLowerCase())||
        c.getDescription().toUpperCase().contains(partialName.toUpperCase()))
        .toList();   
    }

    @Override
    public Course create(Course course) {

        validateCourse(course);

        course.setId(consecutive.getAndIncrement());

        courses.add(course);

        return course;
    }

    @Override
    public Course update(Long id, Course course) {

        validateId(id);
        validateCourse(course);

        var existingCourse = getOneById(id);
        existingCourse.setCode(course.getCode());
        existingCourse.setName(course.getName());
        existingCourse.setInitialDate(course.getInitialDate());
        existingCourse.setFinalDate(course.getFinalDate());
        existingCourse.setDescription(course.getDescription());
        existingCourse.setCredits(course.getCredits());

        return existingCourse;

    }

    @Override
    public void delete(Long id) {
        validateId(id);

        var existingCourse = getOneById(id);
        courses.remove(existingCourse);

    }

    private boolean isBlank(String data){
        return data == null || data.isBlank();
    }

    private void validateId(Long id){
        if (id == null) {
            throw new IllegalArgumentException("El id esta vacio");
        }
        if (id < 0) {
            throw new IllegalArgumentException("El id no puede ser negativo");
        }
    }

    private void validateCourse(Course course){
        if (course == null) {
            throw new IllegalArgumentException("No fue enviado un curso a guardar");
        }
        if (isBlank(course.getName())) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        }
        if (course.getCredits() <= 0) {
            throw new IllegalArgumentException("Los creditos del curso deben ser mayores a 0");
        }
        if (course.getInitialDate().isAfter(course.getFinalDate())) {
            throw new IllegalArgumentException("La fecha de inicio de curso debe ser anterior a la fecha final");
        }
    }

}
