package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.entity.CategorySummary;
import com.example.demo.form.RecordRegistForm;
import com.example.demo.service.CategoryService;
import com.example.demo.service.RecordService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class TopController {
	private final RecordService recordService;
	private final CategoryService categoryService;
	@GetMapping("/top")
	private String Top(Model model) {
		String[] studyTime = recordService.getStudyTime();
		List<CategorySummary> categoryList = categoryService.getCategoryList();
		RecordRegistForm recordRegistForm = new RecordRegistForm();
		model.addAttribute("studyTime",studyTime);
		model.addAttribute("categoryList",categoryList);
		model.addAttribute("recordRegistForm",recordRegistForm);
		return "top";
	}
}
