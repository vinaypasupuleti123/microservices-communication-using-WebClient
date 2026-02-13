package com.example.orderservice.controller;

import com.example.orderservice.service.ProductClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
public class OrderController {

    private final ProductClientService productClientService;

    public OrderController(ProductClientService productClientService) {
        this.productClientService = productClientService;
    }

    @GetMapping("/orders")
    public Mono<List<String>> getOrders() {
        return productClientService.fetchProducts();
    }
}
