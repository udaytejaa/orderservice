package com.example.order_service.controller;


import com.example.order_service.dto.OrderDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {


     @GetMapping({"/{id}"})
    public OrderDTO getOrderById(@PathVariable int id) {
         return new OrderDTO(1, "order");
    }



}
