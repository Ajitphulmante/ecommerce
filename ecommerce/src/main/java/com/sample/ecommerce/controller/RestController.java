package com.sample.ecommerce.controller;

import java.util.Optional;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.sample.ecommerce.entity.Category;
import com.sample.ecommerce.service.CategoryService;

@org.springframework.web.bind.annotation.RestController
@ComponentScan(basePackages = "com.sample.ecommerce.*")
public class RestController {
	
	public CategoryService categoryService;
	
	
	
	public RestController(CategoryService categoryService) {
		super();
		this.categoryService = categoryService;
	}



	@GetMapping("api/public/cateroies")
	public ResponseEntity<Object> getCategories(@RequestParam(defaultValue="0") int page,
			@RequestParam(defaultValue="5") int size,
			@RequestParam(defaultValue="id") String sortBy,
			@RequestParam(defaultValue="true") boolean asc){
		
		Sort sort = asc ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(page,size,sort); 
		return categoryService.getCategories(pageable);
	}
	
	@PostMapping("api/admin/addCategory")
	public ResponseEntity<String> addCategory(@RequestBody Category category){
		return categoryService.addCategory(category);
	}
	
	@DeleteMapping("api/admin/delete/category/{categoryId}")
	public ResponseEntity<String> deleteCategory(@PathVariable Integer categoryId){
		
		return categoryService.deleteCategory(categoryId);
		
	}
	
	@PutMapping("api/admin/update/category/{categoryId}")
	public ResponseEntity<String> updateCategory(@RequestBody Category newCategory,@PathVariable Integer categoryId){
		
		
		return categoryService.updateCategory(newCategory, categoryId);
		
	}

}
