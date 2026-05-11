package com.practice.service;

import java.util.ArrayList;
import java.util.List;

import com.practice.entity.Product;

import jakarta.ejb.Remove;
import jakarta.ejb.Stateful;

@Stateful
public class CartServiceImpl implements CartService {

    private final List<Product> products = new ArrayList<>();

    @Override
    public void addToCart(Product p) {
        products.add(p);
    }

    @Override
    public List<Product> getCartList() {
        return products;
    }

    @Override
    public double getTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    @Override
    public void emptyCart() {
        products.clear();
    }

    @Override
    @Remove
    public void checkout() {
        emptyCart();
    }
    
}