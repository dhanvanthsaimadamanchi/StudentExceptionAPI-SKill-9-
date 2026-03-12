package com.example.student;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import java.time.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<?> handleNotFound(StudentNotFoundException ex){

        Map<String,Object> map=new HashMap<>();
        map.put("time", LocalDateTime.now());
        map.put("message", ex.getMessage());
        map.put("status", HttpStatus.NOT_FOUND.value());

        return new ResponseEntity<>(map,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<?> handleInvalid(InvalidInputException ex){

        Map<String,Object> map=new HashMap<>();
        map.put("time", LocalDateTime.now());
        map.put("message", ex.getMessage());
        map.put("status", HttpStatus.BAD_REQUEST.value());

        return new ResponseEntity<>(map,HttpStatus.BAD_REQUEST);
    }
}