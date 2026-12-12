package com.pratice.springCurd.Repositry;


import com.pratice.springCurd.entity.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepositry {
    public static Student saveStudent(Student studentReq) {
        // save to DB
        System.out.println("Inside Student Repository");
        System.out.println("Exiting Student Repository");

        Student s1 = new Student();
        s1.setName("Bishal Pradhan");
        s1.setAge(23);
        s1.setEmail("bishalpradhan35965@gmail.com");

        s1.setSubject("Spring Framework");

        return s1;
    }
}
