package com.example.demo.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.entity.CategorySummary;
@Mapper
public interface CategoryRepository {

	List<CategorySummary> getCategoryList();
}
