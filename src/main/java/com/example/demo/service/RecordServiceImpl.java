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
	public String[] getStudyTime() {
		// TODO 自動生成されたメソッド・スタブ
		String[] formattedHourMin = new String[2];
		Integer studyTime = recordRepository.getStudyTime();
		if (studyTime != null) {
			formattedHourMin = hourMin(studyTime);			
		}else {
			formattedHourMin[0] = "00";
			formattedHourMin[1] = "00";
		}
		
		return formattedHourMin;
	}

	@Override
	public void insert(RecordSummary record) {
		// TODO 自動生成されたメソッド・スタブ
		recordRepository.insert(record);
	}

	private String[] hourMin(Integer studyTime) {
		Double studyTimeDouble = (double)studyTime / 60;
		String hourMin = Double.toString(studyTimeDouble);
		String hour;
		String min;
		if (hourMin.contains(".")) {
			String[] hourMinSplit = hourMin.split("\\.");
			hour = hourMinSplit[0];
			min = hourMinSplit[1];
			if (min.equals("5")) {
				min = "30";
			}else {
				min = "00";
			}			
		}else {
			hour = hourMin;
			min = "00";
		}

		String[] formattedHourMin = { hour, min };

		return formattedHourMin;

	}
}
