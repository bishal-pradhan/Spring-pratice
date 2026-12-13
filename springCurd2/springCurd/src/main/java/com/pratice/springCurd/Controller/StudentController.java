package com.pratice.springCurd.Controller;

import com.pratice.springCurd.Service.StudentService;
import com.pratice.springCurd.entity.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Student")

public class StudentController {
    private StudentService studentService;

    public StudentController( StudentService studentService){
        this.studentService=studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student>createStudent(@RequestBody Student student){

        Student createdStudent =studentService.createStudent(student);

        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createdStudent);


    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){

        Student studentResp=studentService.getStudent(id);

        if(studentResp==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResp);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> studentList=studentService.getAllStudent();

        if(studentList.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }

    @PutMapping("/Update/{id}")
    public ResponseEntity<Student> UpdateStudent(@PathVariable Long id,@RequestBody Student studentReq){
        Student studentResp=studentService.UpdateStudent(id,studentReq);

        if(studentResp == null){
           return ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        Boolean isDeleted = studentService.deleteStudent(id);

        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Data DELECTED");
    }

}
