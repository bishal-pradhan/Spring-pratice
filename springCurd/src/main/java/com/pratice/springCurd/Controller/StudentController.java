package com.pratice.springCurd.Controller;

import com.pratice.springCurd.Service.StudentService;
import com.pratice.springCurd.entity.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/Student")

public class StudentController {
    private StudentService studentService;

    public StudentController( StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping("/creat")
    public ResponseEntity<Student>createStudent(@RequestBody Student student){
        System.out.println("Enter controller");
        Student createdStudent =studentService.createStudent(student);
        System.out.println("exit controller");
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createdStudent);


    }

}
