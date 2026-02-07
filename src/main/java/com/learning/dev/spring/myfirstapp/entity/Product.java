package com.learning.dev.spring.myfirstapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="product")
public class Product {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="productid")
	private int productid;
	@Column(name="product_name")
	private String product_name;
	
	
	public Product() {
	
	}


	public Product(String product_name) {
		
		this.product_name = product_name;
	}


	public int getProductid() {
		return productid;
	}


	public void setProductid(int productid) {
		this.productid = productid;
	}


	public String getProduct_name() {
		return product_name;
	}


	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}


	@Override
	public String toString() {
		return "Product [productid=" + productid + ", product_name=" + product_name + "]";
	}
	
	
	
}