package com.product.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "product_details")
public class Product {
	
	
	public Product(String productName, String brand, String category, double price, boolean isDelete) {
		super();
		this.productName = productName;
		this.brand = brand;
		this.category = category;
		this.price = price;
		this.isDelete=isDelete;
	}
	private String productName;
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int productId;
	private String brand;
	private String category;
	private double price;
	private boolean isDelete;

}
