package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.CategorySummary;
import com.example.demo.entity.RecordSummary;
import com.example.demo.form.RecordRegistForm;
import com.example.demo.service.CategoryService;
import com.example.demo.service.RecordService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class RecordRegistController {
	private final RecordService recordService;
	private final CategoryService categoryService;
	@PostMapping("/record-regist")
	private String RegistRecord(RecordRegistForm registForm,Model model) {
		
		String[] studyTime = recordService.getStudyTime();
		List<CategorySummary> categoryList = categoryService.getCategoryList();
		RecordRegistForm recordRegistForm = new RecordRegistForm();
		RecordSummary record = new RecordSummary();
		record.setStudyDate(LocalDate.now());
		record.setStudyTime(registForm.getStudyTime());
		record.setCategoryId(registForm.getCategoryId());
		record.setUserId(registForm.getUserId());
		recordService.insert(record);
		model.addAttribute("studyTime",studyTime);
		model.addAttribute("categoryList",categoryList);
		model.addAttribute("recordRegistForm",recordRegistForm);
		return "redirect:/top";
	}
}
