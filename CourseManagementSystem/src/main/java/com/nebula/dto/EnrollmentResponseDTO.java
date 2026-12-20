package com.nebula.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EnrollmentResponseDTO {

	private Long enrollmentId;
	private Long studentId;
	private Long courseId;
	private String msg;
	
	
}
