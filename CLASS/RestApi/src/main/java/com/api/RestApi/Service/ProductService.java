package com.api.RestApi.Service;

import java.util.List;

import com.api.RestApi.Entity.Product;

public interface ProductService {
	public void insertProduct(Product prod);
	public List<Product> getAllProduct();
	public void update(String id,Product prod);
}
