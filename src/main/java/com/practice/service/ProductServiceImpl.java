package com.practice.service;

import java.util.List;

import com.practice.entity.Product;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class ProductServiceImpl implements ProductService {

    @PersistenceContext(name = "practicePU")
    private EntityManager em;

    @Override
    public Product createProduct(Product p) {
        em.persist(p);
        return p;
    }

    @Override
    public List<Product> getList() {
        return em.createQuery("SELECT p FROM Product p", Product.class).getResultList();
    }

    @Override
    public Product findById(Long id) {
        List<Product> products = em
            .createQuery("SELECT p FROM Product p WHERE p.id = :id", Product.class)
            .setParameter("id", id)
            .getResultList();
        if (products.isEmpty()) return null;
        return products.get(0);
    }

}
