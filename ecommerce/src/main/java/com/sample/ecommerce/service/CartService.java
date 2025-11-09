package com.sample.ecommerce.service;

import com.sample.ecommerce.payload.CartDTO;

public interface CartService {
    
	CartDTO addProductToCart(Integer productId,Integer quantity);
}
