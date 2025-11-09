package com.sample.ecommerce.payload;

import java.util.ArrayList;
import java.util.List;

import com.sample.ecommerce.entity.CartItem;
import com.sample.ecommerce.entity.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartDTO {


	private long cartId;
	private User user;
	List<CartItemDTO> cartItems = new ArrayList<>();
	private double totalPrice = 0.0;
}
