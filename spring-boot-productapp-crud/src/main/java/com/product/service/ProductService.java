package com.product.service;

import java.util.List;

import com.product.model.Product;

public interface ProductService {
	void addProduct(Product product);
	void updateProduct(Product product);
	void deleteProduct(int productId);
	List<Product> getAllProduct();
	Product getById(int productId);
}
