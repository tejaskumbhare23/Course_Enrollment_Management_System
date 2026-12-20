package com.nebula.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nebula.dto.CourseRequestDTO;
import com.nebula.dto.CourseResponseDto;
import com.nebula.repository.CourseRepo;
import com.nebula.service.CourseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/courses")
public class CourseController {

	private final CourseService service;

	@PostMapping
	public ResponseEntity<CourseResponseDto> createCourse(@Valid @RequestBody CourseRequestDTO requestDTO) {

		CourseResponseDto response = service.createCourse(requestDTO);

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	@GetMapping("/allcourses")
	public ResponseEntity<List<CourseResponseDto>> getAllCourses(@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "5")int size,@RequestParam (required=false) String title) {
		
		List<CourseResponseDto> allCourses = service.getAllCourses(page, size, title);
		
		return ResponseEntity.ok(allCourses);
		
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<CourseResponseDto> getCourseById(
	        @PathVariable Long id) {

	    CourseResponseDto response = service.getById(id);

	    return ResponseEntity.ok(response);
	}
}
