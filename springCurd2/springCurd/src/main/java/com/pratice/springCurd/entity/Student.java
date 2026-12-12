package com.pratice.springCurd.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity

public class Student {
    @Id
    private Long id;
    private String name;
    private int age;
    private String subject;
    private String Email;

    public String getName() {

        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail(String Email) {
        return this.Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public Long getId(Long id) {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getAge(int age) {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSubject(String subject) {
        return this.subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getEmail() {
        return null;
    }


    public String getSubject() {
        return null;
    }

    public Long getId() {
        return null;
    }

    public int getAge() {
        return 0;
    }
}
