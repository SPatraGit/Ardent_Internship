package com.api.RestApi.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.RestApi.Entity.Product;
import com.api.RestApi.Service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	@Autowired
	ProductService pservice;
	@PostMapping("/addprod")
	public String addProduct(@RequestBody Product prod) {
		pservice.insertProduct(prod);
		return "Product Saved";
	}
	@GetMapping("/view")
	public List<Product> viewAllProduct()
	{
		return pservice.getAllProduct();
		
	}
	
}
