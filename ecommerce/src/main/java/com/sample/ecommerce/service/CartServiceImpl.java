package com.sample.ecommerce.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.stereotype.Service;

import com.sample.ecommerce.entity.Cart;
import com.sample.ecommerce.entity.CartItem;
import com.sample.ecommerce.entity.Product;
import com.sample.ecommerce.exception.APIException;
import com.sample.ecommerce.exception.ResourceNotFoundException;
import com.sample.ecommerce.payload.CartDTO;
import com.sample.ecommerce.repository.CartItemRepo;
import com.sample.ecommerce.repository.CartRepo;
import com.sample.ecommerce.repository.ProductRepo;

@Service
public class CartServiceImpl implements CartService{
	
	@Autowired
	ProductRepo productRepo;
	
	@Autowired
	CartRepo cartRepo;
	
	@Autowired
	CartItemRepo cartItemRepo;
	
	@Autowired
	ModelMapper modelMapper;
	
	@Autowired
	AuthUtil authUtil;

	@Override
	public CartDTO addProductToCart(Integer productId, Integer quantity) {
		// TODO Auto-generated method stub
		// find existing cart or create one
		
		Cart cart = createCart();
		
		
		
	
		// Retrieve Product Details
		Product product = productRepo.findById(productId)
				          .orElseThrow(() -> new ResourceNotFoundException("product","productId",productId));
		
		CartItem cartItem = cartItemRepo.findCartItemByProductIdAndCartId(
				       productId,cart.getCartId()
				);
		
		//Perform validations
		if (cartItem!=null) {
			  throw APIException("Product is already present in cart");
		}
		
		else if (product.getQuantity()==0) {
			 throw APIException("Product is out of stock ");
		}
		
		else if (product.getQuantity() < quantity) {
			 throw APIException("Please, select product quantity less than or equal to :" + product.getQuantity());
		}
		
		//create cart item
		
		CartItem  newCartItem = new CartItem();
		newCartItem.setCart(cart);
		newCartItem.setDiscount(product.getDiscount());
		newCartItem.setProduct(product);
		newCartItem.setProductPrice(product.getSpecialPrize());
		newCartItem.setQuantity(quantity);
		
		//product.setQuantity(product.getQuantity() - quantity);
		
		//save cart item
		CartItem savedCartItem = cartItemRepo.save(newCartItem);
		List<CartItem> cartItems = cart.getCartItems();
		cartItems.add(savedCartItem);
		cart.setCartItems(cartItems);
		cart.setTotalPrice(cart.getTotalPrice() + (product.getSpecialPrize()*quantity));
		
		// return updated cart
		 cartRepo.save(cart);
		 
		 CartDTO cartDTO = new CartDTO();
		 cartDTO.setCartId(cart.getCartId());
		 cartDTO.setCartItems(cart.getCartItems());
		 cartDTO.setTotalPrice(cart.getTotalPrice());
		 cartDTO.setUser(cart.getUser());
		 
		// return cartDTO;
		 
		 return modelMapper.map(cart,cartDTO.getClass());
		 
		
	
	}
	
	private Cart createCart() {
		Cart userCart = cartRepo.findByUserEmail(authUtil.loggedInEmail());
		if (userCart!=null) {
			  return userCart;
		}
		
		Cart cart = new Cart();
		cart.setTotalPrice(0.0);
		cart.setUser(authUtil.loggedInUser());
		Cart newCart = cartRepo.save(cart);
		return newCart;
	}

}
