package com.Ash_E_commerce.E_commerce.service;


import com.Ash_E_commerce.E_commerce.model.Product;
import com.Ash_E_commerce.E_commerce.repo.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.yaml.snakeyaml.events.Event;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    private ProductRepository repo;
    public ProductService(ProductRepository repo) {
        this.repo=repo;
    }

    public List<Product> getAllProducts() {
            return repo.findAll();
    }

    public Product getProduct(Integer prodID) {
        return repo.findById(prodID).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageDate(imageFile.getBytes());
        return repo.save(product);
    }

    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        product.setImageDate(imageFile.getBytes());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        return repo.save(product);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return repo.search(keyword);
    }
}
