package com.sample.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.ecommerce.entity.Category;

@Repository
public interface CategoryRepo extends JpaRepository<Category,Integer>{

}
