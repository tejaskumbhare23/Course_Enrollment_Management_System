package com.nebula.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EnrollmentRequestDTO {

	@NotNull(message = "Student Id is Required")
	private Long studentId;
	
	@NotNull(message="Course ID is required")
	private Long courseId;
}
