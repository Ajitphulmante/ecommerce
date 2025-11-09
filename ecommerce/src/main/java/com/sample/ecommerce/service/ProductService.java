package com.sample.ecommerce.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sample.ecommerce.entity.Category;
import com.sample.ecommerce.entity.Product;
import com.sample.ecommerce.exception.ResourceNotFoundException;
import com.sample.ecommerce.repository.CategoryRepo;
import com.sample.ecommerce.repository.ProductRepo;

@Service
public class ProductService {
	
	public ProductRepo productRepo;
	public CategoryRepo categoryRepo;
	
	
	
	public ProductService(ProductRepo productRepo, CategoryRepo categoryRepo) {
		super();
		this.productRepo = productRepo;
		this.categoryRepo = categoryRepo;
	}



	public  ResponseEntity<Product> addProduct(Integer categoryId,Product product) throws ResourceNotFoundException{
		
		Category category = categoryRepo.findById(categoryId).orElseThrow( () -> 
			  new ResourceNotFoundException());
		
		double prize = product.getPrize();
		int discount = product.getDiscount();
		
		product.setSpecialPrize( prize - (prize * (0.01*discount)));
		//product.setCategoryId(categoryId);
		
		productRepo.save(product);
		
		return new ResponseEntity<Product>(product,HttpStatus.CREATED);
		
	}
	
	public ResponseEntity<Page<Product>> getAllProducts(Pageable pageable){
		 
		 Page<Product> products = productRepo.findAll(pageable);
		 
		 return new ResponseEntity<Page<Product>>(products,HttpStatus.OK);
	}
	
	public ResponseEntity<String> deleteProduct(Integer productId){
		
		Product productEntity = productRepo.findById(productId).orElseThrow(()->
			new ResourceNotFoundException());
			
		productRepo.deleteById(productId);
		return new ResponseEntity<String>("Product deleted successfully",HttpStatus.OK);
	}
	
	public ResponseEntity<String> updateProduct(Product product,Integer productId){
		
		Optional<Product> productEntity = productRepo.findById(productId);
		if (!productEntity.isPresent()){
			return new ResponseEntity<String>("No such productId is present",HttpStatus.OK);
		}
		
		Product newProduct = new Product();
		//newProduct.setCategoryId(product.getCategoryId());
		newProduct.setDescription(product.getDescription());
		newProduct.setDiscount(product.getDiscount());
		newProduct.setImage(product.getImage());
		newProduct.setPrize(product.getPrize());
		newProduct.setProductName(product.getProductName());
		newProduct.setSellerId(product.getSellerId());
		newProduct.setId(productId);
		newProduct.setQuantity(product.getQuantity());
		double prize = product.getPrize();
		int discount = product.getDiscount();
		
		newProduct.setSpecialPrize( prize - (prize * (0.01*discount)));
		
		productRepo.save(newProduct);
	   
		
		return new ResponseEntity<String>("Categroy updated successfully",HttpStatus.OK);
		
	}



	public ResponseEntity<Object> getProductsByCategory(Integer categoryId) {
		// TODO Auto-generated method stub
		Category category = categoryRepo.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("category","categoryId",categoryId));
		
		List<Product> products= productRepo.findByCategoryId(categoryId);
		
		return  new ResponseEntity<Object>(products,HttpStatus.OK);

	}



	public ResponseEntity<Object> getProductByKeyword(String keyword) {
		// TODO Auto-generated method stub
		List<Product> products = productRepo.findByProductNameContainingIgnoreCase(keyword);
		return  new ResponseEntity<Object>(products,HttpStatus.OK);
	}



	
	
	

}
