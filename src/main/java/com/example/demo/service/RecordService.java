package com.example.demo.service;

import com.example.demo.entity.RecordSummary;

public interface RecordService {

	Integer getStudyTime();
	
	void insert(RecordSummary record);
}
