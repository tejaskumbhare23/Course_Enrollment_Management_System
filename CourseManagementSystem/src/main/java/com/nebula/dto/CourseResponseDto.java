package com.nebula.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseResponseDto {

	private Long id;
	private String title;
	private String description;
	private String instructor;
	private Integer duration;
	private Double price;

}
