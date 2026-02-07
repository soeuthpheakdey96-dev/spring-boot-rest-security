package com.learning.dev.spring.myfirstapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning.dev.spring.myfirstapp.entity.Product;




public interface ProductRepository extends JpaRepository<Product, Integer>{

}
