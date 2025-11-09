package com.sample.ecommerce.payload;

import java.util.ArrayList;
import java.util.List;

import com.sample.ecommerce.entity.CartItem;
import com.sample.ecommerce.entity.Category;
import com.sample.ecommerce.entity.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

public class ProductDTO {


	 int id;
	 String description;
	 double prize;
	 int discount;
	 double specialPrize;
	 String productName;
	 int sellerId;
	 String image;
	 int quantity;
	

	 private CategoryDTO category;
	 
	 private User user;
	 
	 List<CartItemDTO> products = new ArrayList<>();
}
