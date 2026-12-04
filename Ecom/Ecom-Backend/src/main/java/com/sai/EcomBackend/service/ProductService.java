package com.sai.EcomBackend.service;

import com.sai.EcomBackend.model.Product;
import com.sai.EcomBackend.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;
    public List<Product> getProducts() {
        return productRepo.findAll();
    }

    public Optional<Product> getProduct(int id) {
        return productRepo.findById(id);
    }
}
