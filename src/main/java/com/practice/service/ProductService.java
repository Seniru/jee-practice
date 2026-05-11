package com.practice.service;

import java.util.List;

import com.practice.entity.Product;

import jakarta.ejb.Local;

@Local
public interface ProductService {
    public Product createProduct(Product p);
    public List<Product> getList();
    public Product findById(Long id);
}