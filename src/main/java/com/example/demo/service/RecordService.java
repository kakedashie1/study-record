package com.example.demo.service;

import com.example.demo.entity.RecordSummary;

public interface RecordService {

	String[] getStudyTime();
	
	void insert(RecordSummary record);
}
