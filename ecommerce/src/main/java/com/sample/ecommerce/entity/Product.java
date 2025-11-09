package com.sample.ecommerce.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity(name = "Product")
public class Product {

	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY )
	 @Column(name = "product_id")
	 int id;
	 @Column(name = "description")
	 String description;
	 
	 @Column(name = "price")
	 double price;
	 
	 @Column(name = "discount")
	 int discount;
	 
	 @Column(name = "specialPrize")
	 double specialPrize;
	 
	 @Column(name = "productName")
	 String productName;
	 
//	 @Column(name = "seller_Id")
//	 int sellerId;
	 
	 @Column(name = "image")
	 String image;
	 
	 @Column(name = "quantity")
	 int quantity;
	
	 
	 @ManyToOne
	 @JoinColumn(name = "category_id")
	 private Category category;
	 
	 @ManyToOne
	 @JoinColumn(name = "seller_id")
	 private User user;
	 
	 @OneToMany(mappedBy = "product" , cascade = {CascadeType.PERSIST,CascadeType.MERGE},fetch = FetchType.EAGER)
	 List<CartItem> products = new ArrayList<>();
	 
	 
	public Product() {
		super();
	}



	public Product(int id, String description, double price, int discount, double specialPrize, String productName, String image, int quantity, Category category) {
		super();
		this.id = id;
		this.description = description;
		this.price = price;
		this.discount = discount;
		this.specialPrize = specialPrize;
		this.productName = productName;
//		this.sellerId = sellerId;
		this.image = image;
		this.quantity = quantity;
		this.category = category;
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getDescription() {
		return description;
	}



	public void setDescription(String description) {
		this.description = description;
	}



	public double getPrize() {
		return price;
	}



	public void setPrize(double prize) {
		this.price = prize;
	}



	public int getDiscount() {
		return discount;
	}



	public void setDiscount(int discount) {
		this.discount = discount;
	}



	public double getSpecialPrize() {
		return specialPrize;
	}



	public void setSpecialPrize(double specialPrize) {
		this.specialPrize = specialPrize;
	}



	public String getProductName() {
		return productName;
	}



	public void setProductName(String productName) {
		this.productName = productName;
	}



//	public int getSellerId() {
//		return sellerId;
//	}
//
//
//
//	public void setSellerId(int sellerId) {
//		this.sellerId = sellerId;
//	}



	public String getImage() {
		return image;
	}



	public void setImage(String image) {
		this.image = image;
	}



	public int getQuantity() {
		return quantity;
	}



	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}



	public Category getCategory() {
		return category;
	}



	public void setCategory(Category category) {
		this.category = category;
	}
	
 
	 
}
