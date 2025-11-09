package com.sample.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.sample.ecommerce.entity.Cart;

@Repository
public interface CartRepo extends JpaRepository<Cart, Integer>{

	@Query("Select c from Cart c where c.user.email = ?1 ")
	Cart findByUserEmail(String email);

}
