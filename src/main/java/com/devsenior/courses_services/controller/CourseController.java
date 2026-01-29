package com.devsenior.courses_services.controller;

import org.springframework.web.bind.annotation.RestController;

import com.devsenior.courses_services.model.Course;
import com.devsenior.courses_services.service.CourseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Tag(name = "Cursos", description = "API para la gestion de cursos academicos")
@RestController
@RequestMapping("/api/cursos")
public class CourseController {

    private CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @Operation(summary = "Listar todos los cursos", description = "Retorna la informacion de los cursos habilitados en el sistema.")
    @ApiResponse(responseCode = "200", description = "Listado de cursos encontrados de manera exitosa.")
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAll();
    }

    @Operation(summary = "Buscar un curso por id", description = "Consulta la informacion del curso con el id dado")
    @ApiResponse(responseCode = "200", description = "Curso encontrado exitosamente")
    @ApiResponse(responseCode = "500", description = "El curso no fue encontrado", content = @Content)
    @GetMapping(value ="/{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getOneById(id);
    }

    @GetMapping("/buscar")
    public List<Course> getCourseContainsText(@RequestParam("nombre") String name) {
        return courseService.getAllThatContainName(name);
    }
    
    @Operation(summary = "Crear un nuevo curso")
    @PostMapping
    public Course createCourse(
        @RequestBody(description = "Datos del nuevo curso a crear", required = true,
                content = @Content(schema = @Schema(implementation = Course.class))) 
        Course course) { 
        course = courseService.create(course);

        return course;
    }

    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id,
        @RequestBody(description = "Datos del nuevo curso a crear", required = true,
            content = @Content(schema = @Schema(implementation = Course.class))) 
        Course course) {
        return courseService.update(id, course);
    }
    
    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id){
        courseService.delete(id);
    }
}
