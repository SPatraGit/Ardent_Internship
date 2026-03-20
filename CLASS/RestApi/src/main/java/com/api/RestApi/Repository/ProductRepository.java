package com.api.RestApi.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.RestApi.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
