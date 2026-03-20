package com.api.RestApi.Service.Serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.RestApi.Entity.Product;
import com.api.RestApi.Repository.ProductRepository;
import com.api.RestApi.Service.ProductService;
@Service
public class ProductServiceimp implements ProductService {

	@Autowired
	ProductRepository prepo;
	
	public void insertProduct(Product prod) {
		prepo.save(prod);
	}

	
	public List<Product> getAllProduct() {
		
		return prepo.findAll();
	}


	
	public void update(String id, Product prod) {
		Product existing=prepo.findById(Integer.parseInt(id)).orElseThrow();
		existing.setName(prod.getName());
		existing.setQuantity(prod.getQuantity());
		existing.setPrice(prod.getPrice());
		prepo.save(existing);
		
	}
	
	

}
