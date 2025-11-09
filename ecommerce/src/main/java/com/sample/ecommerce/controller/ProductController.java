package com.sample.ecommerce.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sample.ecommerce.entity.Category;
import com.sample.ecommerce.entity.Product;
import com.sample.ecommerce.service.ProductService;

@RestController
@RequestMapping("api")
public class ProductController {
	
	private ProductService productService;
	
	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}


	@PostMapping("/admin/category/{categoryId}/add/product")
	public  ResponseEntity<Product> addProduct(@PathVariable Integer categoryId,@RequestBody Product product){
		
		 return productService.addProduct(categoryId, product);
	}
	
	@GetMapping("/public/products")
	public ResponseEntity<Page<Product>>  getProduct(@RequestParam(defaultValue="0") int page,
			@RequestParam(defaultValue="5") int size,
			@RequestParam(defaultValue="id") String sortBy,
			@RequestParam(defaultValue="true") boolean asc){
		
		Sort sort = asc ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(page,size,sort); 
		return productService.getAllProducts(pageable);
	}
	
	@DeleteMapping("/admin/delete/product/{productId}")
	public ResponseEntity<String> deleteCategory(@PathVariable Integer productId){
		
		return productService.deleteProduct(productId);
		
	}
	
	@PutMapping("/admin/update/product/{productId}")
	public ResponseEntity<String> updateCategory(@RequestBody Product product,@PathVariable Integer productId){
		
		
		return productService.updateProduct(product, productId);
		
	}
	
	@GetMapping("/public/category/{categoryId}/products")
	public ResponseEntity<Object> getProductsByCategory(@PathVariable Integer categoryId){
		return productService.getProductsByCategory(categoryId);
	}
	
	@GetMapping("/public/products/keyword/{keyword}")
	public ResponseEntity<Object> getProductByKeyword(@PathVariable String keyword){
		  return productService.getProductByKeyword(keyword);
	}
}
