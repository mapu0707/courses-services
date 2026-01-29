package com.devsenior.courses_services.Exception;

public class CourseNotFoundException extends RuntimeException{

    public CourseNotFoundException(String message){
        super(message);
    }
    
}
