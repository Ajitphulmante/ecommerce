package com.sample.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sample.ecommerce.entity.Category;
import com.sample.ecommerce.exception.ResourceNotFoundException;
import com.sample.ecommerce.repository.CategoryRepo;

@Service
public class CategoryService {

	 public Category category;
	 public CategoryRepo categoryRepo;
	 
	

	public CategoryService(Category category,CategoryRepo categoryRepo) {
		super();
		this.category = category;
		this.categoryRepo = categoryRepo;
	}
	
	public ResponseEntity<Object> getCategories(Pageable pageable){
		Page<Category> categories = categoryRepo.findAll(pageable);
		return new ResponseEntity<>(categories,HttpStatus.OK);
	}
	
	public ResponseEntity<String> addCategory(Category category) {
		categoryRepo.save(category);
		return new ResponseEntity<String>("Categroy created successfully",HttpStatus.CREATED);
	}
	
	public ResponseEntity<String> deleteCategory(Integer categoryId){
		
		Category categoryEntity = categoryRepo.findById(categoryId).orElseThrow(()->
			new ResourceNotFoundException());
			
		
		
		categoryRepo.deleteById(categoryId);
		return new ResponseEntity<String>("Categroy deleted successfully",HttpStatus.OK);
		
	}
	
	public ResponseEntity<String> updateCategory(Category newCategory,Integer categoryId){
		
		Optional<Category> categoryEntity = categoryRepo.findById(categoryId);
		if (!categoryEntity.isPresent()){
			return new ResponseEntity<String>("No such categoryId is present",HttpStatus.OK);
		}
	   
		category.setId(categoryId);
		category.setCategoryName(newCategory.getCategoryName());
		categoryRepo.save(category);
		return new ResponseEntity<String>("Categroy updated successfully",HttpStatus.OK);
		
	}
	
	
	
	
	 
	 
	 
	 
}
