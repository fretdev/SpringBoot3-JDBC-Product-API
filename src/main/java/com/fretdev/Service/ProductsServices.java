package com.fretdev.Service;

import com.fretdev.Model.Product;
import com.fretdev.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductsServices {
    @Autowired
    ProductRepo repo;
    public List<Product> getProducts(){
        return repo.findAll();
    }
    public Product getProductById(int productId) {
        return repo.getProductById(productId);
    }

    public void addProduct(Product product) {
        repo.saveProduct(product);
    }
    public void updateProduct(Product product){
        repo.updateProduct(product);
    }

    public void deleteProduct(int productId) {
        repo.deleteProduct(productId);
    }
}
