package com.ibm.spring_boot_rest_api_crud_operation.dao;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ibm.spring_boot_rest_api_crud_operation.entity.Product;
import com.ibm.spring_boot_rest_api_crud_operation.repository.ProductRepository;

@Repository
public class ProductDao {
	@Autowired
	ProductRepository productRpository;
	
	public Product saveProduct(Product product) {
	  return productRpository.save(product);
	}
	
	public List<Product> saveMultipleProduct(List<Product> product){
		return productRpository.saveAll(product);
	}
	
	public Product getProductById(Integer id) {
		Optional<Product> optional = productRpository.findById(id);
		if(optional.isPresent())
			return optional.get();
		return null;
	}
	
	public List<Product> getAllProduct(){
		return productRpository.findAll();
	}
}
