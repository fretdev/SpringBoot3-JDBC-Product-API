package com.fretdev.controller;

import com.fretdev.Model.Product;
import com.fretdev.Service.ProductsServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductsController {
    @Autowired
    ProductsServices services;
    @RequestMapping("/products")
    public List<Product> getProducts(){
        return services.getProducts();
    }
    @RequestMapping("/products/{productId}")
    public Product getProductById(@PathVariable int productId){
        return services.getProductById(productId);
    }
    @PostMapping("/products")
    public void addProduct(@RequestBody Product product){
        services.addProduct(product);
    }
    @PutMapping("/products")
    public void updateProduct(@RequestBody Product product){
        services.updateProduct(product);
    }
    @DeleteMapping("/products/{productId}")
    public void deleteProduct(@PathVariable int productId){
        services.deleteProduct(productId);
    }
}
