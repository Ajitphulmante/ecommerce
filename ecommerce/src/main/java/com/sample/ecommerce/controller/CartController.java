package com.sample.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.ecommerce.payload.CartDTO;
import com.sample.ecommerce.service.CartService;
import com.sample.ecommerce.service.CartServiceImpl;

@RestController
@RequestMapping("/api")
public class CartController {

	@Autowired
	CartServiceImpl cartSvc;
	
	@PostMapping("/carts/products/{productId}/quantity/{quantity")
	ResponseEntity<CartDTO> addProductToCart(@PathVariable Integer productId,@PathVariable Integer quantity){
		CartDTO cartDto =  cartSvc.addProductToCart(productId,quantity);
		return new ResponseEntity<CartDTO>(cartDto,HttpStatus.CREATED);
	}
}
