package com.example.demo.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class RecordSummary {

	private Integer recordId;
	private LocalDate studyDate;
	private Integer studyTime;
	private Integer categoryId;
	private Integer userId;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
}
