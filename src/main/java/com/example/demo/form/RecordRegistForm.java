package com.example.demo.form;

import java.time.LocalDate;

import lombok.Data;

@Data
public class RecordRegistForm {

	private LocalDate studyDate;
	
	private Integer studyTime;
	
	private Integer categoryId;
	
	private String categoryName;
	
	private Integer userId;
}
