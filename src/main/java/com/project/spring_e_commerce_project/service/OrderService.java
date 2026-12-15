package com.project.spring_e_commerce_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.spring_e_commerce_project.entity.Cart;
import com.project.spring_e_commerce_project.entity.Order;
import com.project.spring_e_commerce_project.entity.User;
import com.project.spring_e_commerce_project.repository.CartRepository;
import com.project.spring_e_commerce_project.repository.OrderRepository;
import com.project.spring_e_commerce_project.repository.UserRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartRepository cartRepository;

    // PLACE ORDER
    public Order placeOrder(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Cart> cartItems = cartRepository.findByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();

        order.setUser(user);

        double total = 0;

        for (Cart cart : cartItems) {

            total += cart.getProduct().getPrice() * cart.getQuantity();

            // SET ORDER FOR EACH CART ITEM
            cart.setOrder(order);
        }

        order.setCartItems(cartItems);

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    // GET ALL ORDERS
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // GET ORDERS BY USER
    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}