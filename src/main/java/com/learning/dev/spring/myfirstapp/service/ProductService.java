package com.learning.dev.spring.myfirstapp.service;


import java.util.List;

import com.learning.dev.spring.myfirstapp.entity.Product;
import com.learning.dev.spring.myfirstapp.entity.Ticket;

public interface ProductService {
	
	
	Product findById(int theid);
	Product saveProduct(Product theproduct);
	void deleteById(int theId);
	void updateProduct(Product product);
	List<Product> findAll();
	
}
