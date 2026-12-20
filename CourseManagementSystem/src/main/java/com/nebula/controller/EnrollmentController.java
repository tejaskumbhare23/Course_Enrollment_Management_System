package com.nebula.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nebula.dto.CourseResponseDto;
import com.nebula.dto.EnrollmentRequestDTO;
import com.nebula.dto.EnrollmentResponseDTO;
import com.nebula.service.EnrollmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class EnrollmentController {

	private final  EnrollmentService service;
	
	@PostMapping("/enrollments")
	public ResponseEntity<EnrollmentResponseDTO> enrollStudent(@Valid @RequestBody EnrollmentRequestDTO requestDTO) {
		EnrollmentResponseDTO resp = service.enrollStudent(requestDTO);
		
		return new ResponseEntity<>(resp,HttpStatus.CREATED);
	}
	
	
	@GetMapping("/students/{studentId}/enrollments")
	public ResponseEntity<List<CourseResponseDto>> getStudentEnrollments(
	        @PathVariable Long studentId) {

	   
	            List<CourseResponseDto> studentEnrollment = service.getStudentEnrollment(studentId);

	    return new  ResponseEntity<>(studentEnrollment,HttpStatus.OK);
	}
}
