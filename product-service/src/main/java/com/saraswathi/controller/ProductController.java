package com.saraswathi.controller;


import com.saraswathi.entity.Product;
import com.saraswathi.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@Slf4j
public class ProductController {

    @Autowired
    private ProductService service;

    // 🔥 Get all products
    @GetMapping
    public ResponseEntity<List<Product> >getProducts(
            @RequestHeader(value="X-User",required = false) String user,
            @RequestHeader(value = "X-Role", required = false) String role) {

        System.out.println("User: " + user + " Role: " + role);
        List<Product>prosucts=service.getAllProducts();
//log.info("user role: {}",role);
        return new ResponseEntity<>(prosucts, HttpStatus.OK);
    }

    // 🔥 Add product (admin use later)
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product pr=service.addProduct(product);
        return new ResponseEntity<>(pr,HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.findById(id);
    }
}