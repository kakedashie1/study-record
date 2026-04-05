package com.example.demo.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.demo.entity.RecordSummary;

@Mapper
public interface RecordRepository {

	Integer getStudyTime();
	
	void insert(@Param("record")RecordSummary record);
}
