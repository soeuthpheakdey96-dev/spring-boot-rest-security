package com.learning.dev.spring.myfirstapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learning.dev.spring.myfirstapp.dao.ProductRepository;

import com.learning.dev.spring.myfirstapp.entity.Product;

import jakarta.transaction.Transactional;
import tools.jackson.databind.json.JsonMapper;

@Service
public class ProductServicemlpl implements ProductService{

	private ProductRepository productRepository;
	
	 private JsonMapper jsonMapper;
	
	 @Autowired
	 public ProductServicemlpl(ProductRepository productRepository,JsonMapper jsonMapper) {
		
		this.productRepository = productRepository;
		
		this.jsonMapper = jsonMapper;
	}
	@Override
	public List<Product> findAll() {
		
		return productRepository.findAll();
	}

	@Override
	public Product findById(int theid) {
		Optional<Product>result = productRepository.findById(theid);
		
		Product productRepository = null;
		if(result.isPresent()) {
			productRepository = result.get();
		}
		else {
			//System.out.println("Did not find Departments id"+id);
			throw new RuntimeException("Did not find Product id - " + theid);
		}
		return productRepository;
	}


	@Override
	@Transactional
	public Product saveProduct(Product theproduct) {
		
		return productRepository.save(theproduct);
	}
	@Override
	@Transactional
	public void deleteById(int theId) {
	
		productRepository.deleteById(theId);
}
	@Override
	@Transactional
	public void updateProduct(Product product) {
		
		productRepository.save(product);
	}
	
	

}
