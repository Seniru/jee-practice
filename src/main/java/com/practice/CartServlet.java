package com.practice;

import java.io.IOException;

import com.practice.entity.Product;
import com.practice.service.CartService;
import com.practice.service.ProductService;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Inject
    private CartService cart;

    @EJB
    private ProductService productService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.getWriter().println(cart.getCartList());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        Long id = Long.valueOf(req.getParameter("productId"));
        Product p = productService.findById(id);
        if (p == null) {
            res.setStatus(404);
            res.getWriter().println("product not found");
            return;
        }
        cart.addToCart(p);
        res.getWriter().println("added: " + p.getName());
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        cart.checkout();
        res.getWriter().println("checked out");
    }
}