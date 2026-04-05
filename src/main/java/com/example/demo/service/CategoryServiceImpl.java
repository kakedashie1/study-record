package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.CategorySummary;
import com.example.demo.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepository;
	@Override
	@Transactional(readOnly = true)
	public List<CategorySummary> getCategoryList() {
		// TODO 自動生成されたメソッド・スタブ
		List<CategorySummary> categoryList = categoryRepository.getCategoryList();
		return categoryList;
	}

}
