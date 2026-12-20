package com.nebula.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequestDTO {

	@NotBlank(message = "Course Name is required")
	private String title;
	
	@NotBlank(message = "short description is required")
	private String description;
	
	@NotBlank(message="Instructor name is required")
	private String instructor;
	
	@NotNull(message = "mention the Duration")
	@Positive(message = "Duration should be in positive value")
	private Integer duration;
	
	@NotNull(message = "Price is required")
	@Positive(message = "Price must be Positive")
	private Double price;
}
