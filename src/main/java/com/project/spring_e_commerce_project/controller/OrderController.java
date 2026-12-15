package com.project.spring_e_commerce_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.spring_e_commerce_project.entity.Order;
import com.project.spring_e_commerce_project.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    // PLACE ORDER
    @PostMapping("/place/{userId}")
    public Order placeOrder(@PathVariable Long userId) {
        return service.placeOrder(userId);
    }

    // GET ALL ORDERS
    @GetMapping
    public List<Order> getAll() {
        return service.getAllOrders();
    }

    // GET ORDERS BY USER
    @GetMapping("/user/{userId}")
    public List<Order> getByUser(@PathVariable Long userId) {
        return service.getOrdersByUser(userId);
    }
}

//localhost:2003/orders/place/1------------->insert
//{
//	  "totalAmount": 110000,
//	  "user": {
//	    "id": 1
//	  },
//	  "cartItems": [
//	    {
//	      "id": 1
//	    }
//	  ]
//	}


//**------- Response

//{
//    "id": 1,
//    "totalAmount": 160000.0,
//    "user": {
//        "id": 1,
//        "name": "Basamma",
//        "email": "basamma@gmail.com",
//        "password": "$2a$10$j0mLcSjycTRU2OuYOpNLZuTGZY2TcmFj/wGI5/tp2Xt187nGsLTp."
//    },
//    "cartItems": [
//        {
//            "id": 1,
//            "quantity": 2,
//            "user": {
//                "id": 1,
//                "name": "Basamma",
//                "email": "basamma@gmail.com",
//                "password": "$2a$10$j0mLcSjycTRU2OuYOpNLZuTGZY2TcmFj/wGI5/tp2Xt187nGsLTp."
//            },
//            "product": {
//                "id": 1,
//                "name": "iPhone 15",
//                "price": 80000.0,
//                "quantity": 10
//            }
//        }
//    ]
//}