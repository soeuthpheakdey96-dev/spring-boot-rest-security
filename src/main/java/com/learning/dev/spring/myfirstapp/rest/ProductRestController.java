package com.learning.dev.spring.myfirstapp.rest;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning.dev.spring.myfirstapp.dao.TicketRepository;
import com.learning.dev.spring.myfirstapp.entity.Product;
import com.learning.dev.spring.myfirstapp.entity.Ticket;
import com.learning.dev.spring.myfirstapp.service.ProductService;
import com.learning.dev.spring.myfirstapp.service.TicketService;

import tools.jackson.databind.json.JsonMapper;

@RestController
@RequestMapping("/api")
public class ProductRestController {

	private JsonMapper jsonMapper;

	private ProductService productService;
	
	public ProductRestController(ProductService productService,JsonMapper jsonMapper) {
		
		this.productService = productService;
		
		this.jsonMapper = jsonMapper;

}
	
	@GetMapping("product")
	public List<Product> getAllProduct() {
		return productService.findAll();
	}
	
	@GetMapping("product/{productid}")
	public Product GetProductById(@PathVariable int productid) {
		Product theDes = productService.findById(productid);

	        if (theDes == null) {
	            throw new RuntimeException("Product id not found - " + productid);
	        }

	        return theDes;
	    }
	
	
	 @DeleteMapping("/product/{productid}")
	    public void deleteById(@PathVariable int productid) {
	    	
		 Product temptk = productService.findById(productid);
			
			if (temptk == null) {
				throw new RuntimeException("Product id not found - " + productid);
			}
			
			productService.deleteById(productid);
	    }
	 
	 @PutMapping("/product") 
	 public Product updateAll(@RequestBody Product theProduct) {
	    
	     
	     return productService.saveProduct(theProduct);
	 }
	 @PatchMapping("/product/{ticketsid}")
	     public Product updateProduct(@PathVariable int ticketsid, 
	    		@RequestBody Map<String, Object> patchPayLoad) {
		 
		 Product tempEmp = productService.findById(ticketsid);
		 
		 if (tempEmp == null) {
			  
		    throw new RuntimeException("Product id not found - " + ticketsid);
		 }
		    if(patchPayLoad.containsKey("id")) {
		  	  
		  	   throw new RuntimeException("Product id cannot be modified. Remove 'id' from request body.");
		    }
		    
		    Product pathedEmp  = jsonMapper.updateValue(tempEmp, patchPayLoad);
		  	
		    Product dbTicket = productService.saveProduct(pathedEmp);
		  	
		 return dbTicket;
	 }
	  
	 @PostMapping("/product")
	    public Product save(@RequestBody Product theEmp) {
	    	
		
		 Product resEmp = productService.saveProduct(theEmp);
		 
	    	return resEmp;
	    }

	 @DeleteMapping("product")
	 public void deleteAllProduct() {
			
		 productService.deleteById(0);
}
}