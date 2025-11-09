package com.sample.ecommerce.payload;

import com.sample.ecommerce.entity.Cart;
import com.sample.ecommerce.entity.Product;

import lombok.Data;

@Data
public class CartItemDTO {

	private long cartItemId;
	private Cart cart;
	private Product product;
	private Integer quantity;
	private double discount;
	private double productPrice;

}
