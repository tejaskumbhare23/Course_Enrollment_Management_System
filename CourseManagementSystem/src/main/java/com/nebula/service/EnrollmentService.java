package com.nebula.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.nebula.dto.CourseResponseDto;
import com.nebula.dto.EnrollmentRequestDTO;
import com.nebula.dto.EnrollmentResponseDTO;
import com.nebula.entity.Course;
import com.nebula.entity.Enrollment;
import com.nebula.entity.Student;
import com.nebula.exception.DuplicateEnrollmentException;
import com.nebula.exception.ResourceNotFoundException;
import com.nebula.repository.CourseRepo;
import com.nebula.repository.EnrollmentRepo;
import com.nebula.repository.StudentRepo;

import io.swagger.v3.oas.annotations.servers.Server;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

	private final StudentRepo studentRepo;
	private final CourseRepo courseRepo;
	private final EnrollmentRepo enrollmentRepo;

	public EnrollmentResponseDTO enrollStudent(EnrollmentRequestDTO requestDTO) {
		Optional<Student> byId = studentRepo.findById(requestDTO.getStudentId());

		Student student;
		if (byId.isPresent()) {
			 student = byId.get();
		} else {
			throw new ResourceNotFoundException("Student Not Found");
		}

		Optional<Course> byId2 = courseRepo.findById(requestDTO.getCourseId());
		Course course;

		if (byId2.isPresent()) {
			 course = byId2.get();
		} else {
			throw new ResourceNotFoundException("Course Not Found");
		}

		if (enrollmentRepo.existsByStudentAndCourse(student, course)) {
			throw new DuplicateEnrollmentException("Student already enrolled in this course");
		}

		Enrollment enrollment = new Enrollment();
		enrollment.setStudent(student);
		enrollment.setCourse(course);
		Enrollment save = enrollmentRepo.save(enrollment);
		
		
		EnrollmentResponseDTO responseDTO=new EnrollmentResponseDTO();
		responseDTO.setEnrollmentId(save.getId());
		responseDTO.setStudentId(student.getId());
		responseDTO.setCourseId(course.getId());
		responseDTO.setMsg("STUDENT ENROLLED SUCCESSFULLY");
		
		return responseDTO;
		
		
		}
	public List<CourseResponseDto> getStudentEnrollment(long studentId) {
		if(!studentRepo.existsById(studentId)) {
		throw new ResourceNotFoundException("Student Not Found");
	}
		List<Enrollment> byStudentId = enrollmentRepo.findByStudentId(studentId);
		
		List<CourseResponseDto> courses=new ArrayList<>();
		for(Enrollment enroll:byStudentId) {
			
			Course course= enroll.getCourse();
			
			CourseResponseDto dto=new CourseResponseDto();
			dto.setId(course.getId());
			dto.setTitle(course.getTitle());
		    dto.setDescription(course.getDescription());
		    dto.setInstructor(course.getInstructor());
		    dto.setDuration(course.getDuration());
		    dto.setPrice(course.getPrice());

		    courses.add(dto);
	
		}
		return courses;

}
}
