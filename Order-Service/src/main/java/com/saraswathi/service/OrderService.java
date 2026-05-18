package com.saraswathi.service;

import com.saraswathi.dto.OrderDto;
import com.saraswathi.dto.Product;
import com.saraswathi.entity.OrderEntity;
import com.saraswathi.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private ProductClient productClient;

    @Autowired
    private OrderRepository orderRepository;

    @CircuitBreaker(name = "productService", fallbackMethod = "fallbackProduct")
    public Product getProductById(Long productId) {
        return productClient.getProductById(productId);
    }

    public OrderEntity saveOrder(String user,
                                 Product product,
                                 int quantity,
                                 String status) {

        OrderEntity order = new OrderEntity();

        order.setUserName(user);
        order.setProductId(product.getId());
        order.setProductName(product.getName());
        order.setQuantity(quantity);
        order.setPrice(product.getPrice());
        order.setStatus(status);

        OrderEntity saved = orderRepository.save(order);

        System.out.println("ORDER SAVED : " + saved);

        return saved;
    }

    // fallback
    public Product fallbackProduct(Long productId, Exception ex) {

        Product product = new Product();

        product.setId(productId);
        product.setName("Service Down Product");
        product.setQuantity(0);
        product.setPrice(0);

        return product;
    }

    public List<OrderDto>getAllOrders(){
        List<OrderEntity>orders=orderRepository.findAll();
        List<OrderDto>dto=new ArrayList<>();
        for(OrderEntity entity:orders){
            OrderDto order=OrderDto.builder()
                    .productId(entity.getProductId())
                    .productName(entity.getProductName())
                    .price(entity.getPrice())
                    .quantity(entity.getQuantity())
                    .status(entity.getStatus())
                    .userName(entity.getUserName())
                    .build();
            dto.add(order);

        }
        return dto;
    }
}