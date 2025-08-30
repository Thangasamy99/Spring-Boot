package com.product;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.product.model.Product;
import com.product.service.ProductServiceImpl;

@SpringBootApplication
public class SpringBootProductappApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProductappApplication.class, args);
	}

	@Autowired
	private ProductServiceImpl productServiceImpl;
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
//		Product product=new Product("Mobile", "Realme", "Electronics", 40000,false);
//		Product product1=new Product("Mobile", "Oneplus", "Electronics", 40000,false);
		//productServiceImpl.addProduct(product);
		
		productServiceImpl.getAllProduct().forEach(System.out::println);
		
		productServiceImpl.getById(1);
		//System.out.println(product);
		
//		product1.setProductName("Vivo");
//		product1.setProductId(2);
		//productServiceImpl.updateProduct(product1);
//		System.out.println(product1);
//		System.out.println(product);
		List<Product> products=productServiceImpl.getAllProduct();
		
	System.out.println(products);	
	}

}
