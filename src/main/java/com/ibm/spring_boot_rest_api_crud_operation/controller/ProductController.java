package com.ibm.spring_boot_rest_api_crud_operation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.spring_boot_rest_api_crud_operation.dao.ProductDao;
import com.ibm.spring_boot_rest_api_crud_operation.entity.Product;


@RequestMapping(value="/product")
@RestController
public class ProductController {
	 @Autowired
	ProductDao pd;
	 
	 @PostMapping(value="/saveProduct")
	 public Product saveProductController(@RequestBody Product product) {
		 return pd.saveProduct(product);
	 }
	
	@GetMapping(value="/getProductDetails")
	public String getProductDetails() {
		return "my product details from here ";
	}
	
	@GetMapping(value="/getProductById/{id}")
	public Product getProductById(@PathVariable Integer id) {
		return pd.getProductById(id);
	}
	
	@PostMapping(value="/saveMultiProduct")
	public List<Product> saveMulti(@RequestBody List<Product> product){
		return pd.saveMultipleProduct(product);
	}
	
	@GetMapping("/getAllProduct")
	public List<Product> getAllProduct(){
		return pd.getAllProduct();
	}
}
