package com.example.SpringSecurityApplication.Service;

import com.example.SpringSecurityApplication.Entity.Product;
import com.example.SpringSecurityApplication.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepo;

    public ProductService(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    public List<Product> getAllProducts(){
        return productRepo.findAll();
    }

    public Optional<Product> getById(Integer PId){
        return productRepo.findById(PId);
    }

    public Product createProduct(Product product){
        return productRepo.save(product);
    }

    public void DeleteAll(){
        productRepo.deleteAll();
    }

    public void DeleteById(Integer PId){
        productRepo.deleteById(PId);
    }

}
