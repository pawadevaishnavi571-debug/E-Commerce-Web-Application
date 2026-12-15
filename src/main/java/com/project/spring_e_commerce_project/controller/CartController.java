package com.project.spring_e_commerce_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.spring_e_commerce_project.entity.Cart;
import com.project.spring_e_commerce_project.service.CartService;

@RestController
@RequestMapping("/carts")
public class CartController {

    @Autowired
    private CartService service;

    // ADD TO CART
   
    @PostMapping
    public Cart addToCart(@RequestBody Cart cart) {
        return service.addToCart(cart);
    }

    // GET USER CART
    @GetMapping("/user/{userId}")
    public List<Cart> getCartByUser(@PathVariable Long userId) {
        return service.getCartByUser(userId);
    }

    // DELETE CART ITEM
    @DeleteMapping("/{id}")
    public String deleteCartItem(@PathVariable Long id) {
        service.deleteCartItem(id);
        return "Cart item deleted";
    }
}



//{---------->insert
//	  "quantity": 2,
//	  "user": {
//	    "id": 1
//	  },
//	  "product": {
//	    "id": 1
//	  }
//	}


//**-------Response

//{
//    "id": 1,
//    "quantity": 2,
//    "user": {
//        "id": 1,
//        "name": "Basamma",
//        "email": "basamma@gmail.com",
//        "password": "$2a$10$j0mLcSjycTRU2OuYOpNLZuTGZY2TcmFj/wGI5/tp2Xt187nGsLTp."
//    },
//    "product": {
//        "id": 1,
//        "name": "iPhone 15",
//        "price": 80000.0,
//        "quantity": 10
//    }
//}