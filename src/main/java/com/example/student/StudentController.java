package com.example.student;

import org.springframework.web.bind.annotation.*;
import com.example.student.model.Student;
import com.example.student.exception.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){

        if(id<=0)
            throw new InvalidInputException("ID must be positive");

        if(id!=1)
            throw new StudentNotFoundException("Student not found");

        return new Student(1,"Ravi");
    }
}