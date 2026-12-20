package com.nebula.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nebula.dto.CourseRequestDTO;
import com.nebula.dto.CourseResponseDto;
import com.nebula.entity.Course;
import com.nebula.exception.ResourceNotFoundException;
import com.nebula.repository.CourseRepo;

import jakarta.websocket.server.ServerEndpoint;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseService {

	private final CourseRepo repo;

	public CourseResponseDto createCourse(CourseRequestDTO requestDTO) {
		Course course = new Course();
		course.setTitle(requestDTO.getTitle());
		course.setDescription(requestDTO.getDescription());
		course.setInstructor(requestDTO.getInstructor());
		course.setDuration(requestDTO.getDuration());
		course.setPrice(requestDTO.getPrice());

		Course save = repo.save(course);

		CourseResponseDto response = new CourseResponseDto();
		response.setId(save.getId());
		response.setTitle(save.getTitle());
		response.setDescription(save.getDescription());
		response.setInstructor(save.getInstructor());
		response.setDuration(save.getDuration());
		response.setPrice(save.getPrice());

		return response;
	}

	public List<CourseResponseDto> getAllCourses(int page, int size, String title) {
		Pageable pagable = PageRequest.of(page, size);

//		Page<Course> coursePage;
		Page<Course> all;
		if (title != null && !title.equals("")) {
			all=repo.findByTitleContainingIgnoreCase(title, pagable);
		}else {
			all = repo.findAll(pagable);
		}
		
		List<CourseResponseDto> response=new ArrayList<>();
		for(Course course:all.getContent()) {
			CourseResponseDto dto=new CourseResponseDto();
			dto.setId(course.getId());
			dto.setTitle(course.getTitle());
	        dto.setDescription(course.getDescription());
	        dto.setInstructor(course.getInstructor());
	        dto.setDuration(course.getDuration());
	        dto.setPrice(course.getPrice());
	        
	        response.add(dto);
		}
		return response;
	}
	
	public CourseResponseDto getById(Long id) {
	Optional<Course>byId=repo.findById(id);
		if(byId.isPresent()) {
		Course course = byId.get();
		CourseResponseDto dto = new CourseResponseDto();

        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setDescription(course.getDescription());
        dto.setInstructor(course.getInstructor());
        dto.setDuration(course.getDuration());
        dto.setPrice(course.getPrice());

        return dto;
		}
	    throw new ResourceNotFoundException("Course not found with id: " + id);
	}

}
