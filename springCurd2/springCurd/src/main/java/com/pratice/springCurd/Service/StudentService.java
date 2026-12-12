package com.pratice.springCurd.Service;

import com.pratice.springCurd.Repositry.StudentRepository;
import com.pratice.springCurd.Repositry.StudentRepository;
import com.pratice.springCurd.entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){

        this.studentRepository=studentRepository;
    }

    public Student createStudent(Student studentReq){

        Student studentResp= studentRepository.save(studentReq);

        return studentResp;

    }
    public Student getStudent(Long id){
        Optional<Student>studentResp=studentRepository.findById(id);

        if(studentResp.isPresent()){
            return studentResp.get();
        }
        return null;
    }
    public List<Student> getAllStudent(){
        List<Student> studentList=studentRepository.findAll();

        return studentList;
    }
    public Student UpdateStudent(Long id,Student studentReq){
        Optional<Student> existingStudent=studentRepository.findById(id);

        if(existingStudent.isEmpty()){
            return null;
        }
        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.getAge(studentReq.getAge());
        studentToSave.getId(studentReq.getId());
        studentToSave.getSubject(studentReq.getSubject());
        studentToSave.getEmail(studentReq.getEmail());

        return studentRepository.save(studentToSave);
    }
    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById((long) id);

        if(!isStudent) return false;

        studentRepository.deleteById((long) id);

        return true;
    }


}
