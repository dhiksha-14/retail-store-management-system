package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {
    
    @Autowired
    private ProductRepo productRepo;
    
    @Override
    public Product addProduct(Product product) {
        return productRepo.save(product);
    }
    
    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }
    
    @Override
    public Product getProductById(Integer id) {
        return productRepo.findById(id).orElse(null);
    }
    
    @Override
    public Product updateProduct(Integer id, Product product) {
        if (productRepo.existsById(id)) {
            product.setProductId(id);
            return productRepo.save(product);
        }
        return null;
    }
}
