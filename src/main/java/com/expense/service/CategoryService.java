package com.expense.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.expense.dto.CategoryDto;
import com.expense.entity.Category;
import com.expense.exception.ResourceNotFoundException;
import com.expense.mapper.CategoryMapper;
import com.expense.repository.CategoryRepo;

@Service
public class CategoryService {
	
	private final CategoryRepo categoryRepo;
	
	public CategoryService(CategoryRepo categoryRepo) {
		this.categoryRepo = categoryRepo;
	}
	
	
	public CategoryDto saveCategory(CategoryDto categoryDto) {
		
		Category category = CategoryMapper.mapToCategory(categoryDto);
		
		Category savedcategory = categoryRepo.save(category);
		
		return CategoryMapper.mapToCategoryDto(savedcategory);
		
	}
	
	public List<CategoryDto> getAllCategories(){
		List<Category> categories = categoryRepo.findAll();
		return categories.stream().map((category)-> CategoryMapper.mapToCategoryDto(category))
				.collect(Collectors.toList());
		
	}
	
	public CategoryDto getById(Long id) {
		
		Category category = categoryRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("category not found"));
		return CategoryMapper.mapToCategoryDto(category);
		
	}
	
	public CategoryDto updateCategory(Long Id, CategoryDto categoryDto) {


        Category category = categoryRepo.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " +Id));
        
        category.setName(categoryDto.name());
        Category updatedCategory = categoryRepo.save(category);
        return CategoryMapper.mapToCategoryDto(updatedCategory);

      
     }
	
	public void deleteCategory(Long id) {
		Category category = categoryRepo.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Category not found with id:"+ id));
		
		categoryRepo.deleteById(id);
	}

}
