package com.sample.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.sample.ecommerce.entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer>{

	List<Product> findByCategoryId(Integer categoryId);

	
	List<Product> findByProductNameContainingIgnoreCase(String keyword);

//	@Query("Select p from Product p Where LOWER(p.productName) like LOWER(CONCAT('%',:keyword,'%' ))")
//	List<Product> findByKeyword(String keyword);

}
