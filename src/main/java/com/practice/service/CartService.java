package com.practice.service;

import java.util.List;

import com.practice.entity.Product;

import jakarta.ejb.Local;


@Local
public interface CartService {
    public void addToCart(Product p);
    public List<Product> getCartList();
    public double getTotal();
    public void emptyCart();
    public void checkout();
}