package com.project.spring_e_commerce_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.spring_e_commerce_project.entity.Cart;
import com.project.spring_e_commerce_project.entity.Product;
import com.project.spring_e_commerce_project.entity.User;
import com.project.spring_e_commerce_project.repository.CartRepository;
import com.project.spring_e_commerce_project.repository.ProductRepository;
import com.project.spring_e_commerce_project.repository.UserRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    // ADD TO CART
    public Cart addToCart(Cart cart) {

        Long userId = cart.getUser().getId();
        Long productId = cart.getProduct().getId();

        User user = userRepository.findById(userId).orElse(null);
        Product product = productRepository.findById(productId).orElse(null);

        cart.setUser(user);
        cart.setProduct(product);

        return cartRepository.save(cart);
    }

    // GET CART BY USER
    public List<Cart> getCartByUser(Long userId) {
        return cartRepository.findByUserId(userId);
    }

    // DELETE CART ITEM
    public void deleteCartItem(Long id) {
        cartRepository.deleteById(id);
    }
}