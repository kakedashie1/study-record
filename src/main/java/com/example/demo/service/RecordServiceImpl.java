package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.RecordSummary;
import com.example.demo.repository.RecordRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RecordServiceImpl implements RecordService {

	private final RecordRepository recordRepository;
	
	@Override
	@Transactional(readOnly = true)
	public Integer getStudyTime() {
		// TODO 自動生成されたメソッド・スタブ
		Integer studyTime = recordRepository.getStudyTime();
		return studyTime;
	}

	@Override
	public void insert(RecordSummary record) {
		// TODO 自動生成されたメソッド・スタブ
		 recordRepository.insert(record);
	}
}
