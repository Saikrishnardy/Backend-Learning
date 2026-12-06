package com.sai.EcomBackend.service;

import com.sai.EcomBackend.model.Product;
import com.sai.EcomBackend.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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

    public Product addProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());
        return productRepo.save(product);
    }

    public Product updateProduct(Integer id, Product updatedProduct, MultipartFile updatedImageFile) throws IOException {

        Product product = productRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        product.setName(updatedProduct.getName());
        product.setBrand(updatedProduct.getBrand());
        product.setDescription(updatedProduct.getDescription());
        product.setPrice(updatedProduct.getPrice());
        product.setCategory(updatedProduct.getCategory());
        product.setReleaseDate(updatedProduct.getReleaseDate());
        product.setProductAvailable(updatedProduct.isProductAvailable());
        product.setStockQuantity(updatedProduct.getStockQuantity());

        if (updatedImageFile != null && !updatedImageFile.isEmpty()) {
            product.setImageName(updatedImageFile.getOriginalFilename());
            product.setImageType(updatedImageFile.getContentType());
            product.setImageData(updatedImageFile.getBytes());
        }

        return productRepo.save(product);
    }
    public void deleteProduct(Integer id) {
        productRepo.deleteById(id);
    }

    public List<Product> searchByKeyWord(String keyword) {
        return productRepo.searchByKeyWord(keyword);
    }
}
