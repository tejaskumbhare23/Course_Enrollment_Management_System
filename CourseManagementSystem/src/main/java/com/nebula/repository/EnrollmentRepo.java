package com.nebula.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nebula.entity.Course;
import com.nebula.entity.Enrollment;
import com.nebula.entity.Student;

public interface EnrollmentRepo extends JpaRepository<Enrollment, Long>{


	List<Enrollment> findByStudentId(Long studentId);
	boolean existsByStudentAndCourse(Student student,Course course);
}
