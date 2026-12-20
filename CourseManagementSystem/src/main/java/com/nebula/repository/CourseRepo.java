package com.nebula.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.nebula.entity.Course;

public interface CourseRepo extends JpaRepository<Course, Long> {

	Page<Course> findByTitleContainingIgnoreCase(String title,Pageable page);

	Optional<Course> findById(int id);
}
