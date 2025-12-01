package com.expense.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expense.dto.CategoryDto;
import com.expense.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	
	private final CategoryService categoryService;
	
	CategoryController(CategoryService categoryService){
		this.categoryService = categoryService;
	}
	
	
	@GetMapping
	public ResponseEntity<List<CategoryDto>> getAllCategories() {
		List<CategoryDto> categories = categoryService.getAllCategories();
		return ResponseEntity.ok(categories);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<CategoryDto> getCategory(@PathVariable Long id){
		CategoryDto category = categoryService.getById(id);
		return ResponseEntity.ok(category);
	}
	
	@PostMapping
	public ResponseEntity<CategoryDto> createCategory( @RequestBody CategoryDto categorydto){
		CategoryDto category = categoryService.saveCategory(categorydto);
		return new ResponseEntity<>(category, HttpStatus.CREATED);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<CategoryDto> updateCategory(@PathVariable Long id,
			@RequestBody CategoryDto categoryDto){
		
		CategoryDto category = categoryService.updateCategory(id, categoryDto);
		return ResponseEntity.ok(category);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteCategory(@PathVariable Long id){
		categoryService.deleteCategory(id);
		return ResponseEntity.ok("Deleted Successfully");
	}

}
