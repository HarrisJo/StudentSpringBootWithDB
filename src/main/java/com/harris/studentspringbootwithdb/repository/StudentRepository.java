package com.harris.studentspringbootwithdb.repository;

import com.harris.studentspringbootwithdb.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
