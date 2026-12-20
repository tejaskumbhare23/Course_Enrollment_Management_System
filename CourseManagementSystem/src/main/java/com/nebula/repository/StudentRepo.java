package com.nebula.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nebula.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {

}
