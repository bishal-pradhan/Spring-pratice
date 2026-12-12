package com.pratice.springCurd.Service;

import com.pratice.springCurd.Repositry.StudentRepositry;
import com.pratice.springCurd.entity.Student;
import org.springframework.stereotype.Service;

@Service

public class StudentService {
    private StudentRepositry studentRepositry;

    public StudentService(StudentRepositry studentRepositry){
        this.studentRepositry=studentRepositry;
    }

    public Student createStudent(Student studentReq){
        System.out.println("Enter Service");
        Student studentResp=StudentRepositry.saveStudent(studentReq);
        System.out.println("exit Service");
        return studentResp;

    }
}
