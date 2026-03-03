package com.harris.studentspringbootwithdb.service;

import com.harris.studentspringbootwithdb.entity.Student;
import com.harris.studentspringbootwithdb.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student getStudent(int rollNo, String name, int age, String email) {
        Student student = new Student(rollNo, name, age, email);
        return studentRepository.save(student);
    }
}
