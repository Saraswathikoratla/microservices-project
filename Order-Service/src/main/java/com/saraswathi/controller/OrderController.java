package com.saraswathi.controller;

import com.saraswathi.dto.OrderDto;
import com.saraswathi.dto.OrderRequest;
import com.saraswathi.dto.OrderResponse;
import com.saraswathi.dto.Product;
import com.saraswathi.service.OrderService;
import com.saraswathi.service.ProductClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@Slf4j
public class OrderController {


    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }
        @GetMapping("/all")
        public ResponseEntity<List<OrderDto>> getOrders (
                @RequestHeader(value = "X-User", required = false) String user ,
                @RequestHeader(value = "X-Role", required = false) String role){
            System.out.println("role.." + role);
            log.info("role  {}     : ", role);
          List<OrderDto> allOrders=service.getAllOrders();
            return new ResponseEntity<>(allOrders, HttpStatus.OK);

        }

    @PostMapping
    public OrderResponse placeOrder(
            @RequestHeader("X-User") String user,
            @RequestBody OrderRequest request) {

        Product product = service.getProductById(request.getProductId());

        OrderResponse response = new OrderResponse();

        response.setUser(user);
        response.setProduct(product);

        // Product service down
        if (product == null || product.getQuantity() == 0) {

            service.saveOrder(
                    user,
                    product,
                    request.getQuantity(),
                    "FAILED"
            );

            response.setMessage("Product service unavailable");

            return response;
        }

        // Insufficient stock
        if (product.getQuantity() < request.getQuantity()) {

            service.saveOrder(
                    user,
                    product,
                    request.getQuantity(),
                    "INSUFFICIENT_STOCK"
            );

            response.setMessage("Insufficient stock");

            return response;
        }

        // Success order
        service.saveOrder(
                user,
                product,
                request.getQuantity(),
                "SUCCESS"
        );

        response.setMessage("Order placed successfully");

        return response;
    }
    }
