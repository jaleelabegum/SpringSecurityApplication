package com.example.SpringSecurityApplication.Controller;

import com.example.SpringSecurityApplication.Entity.Product;
import com.example.SpringSecurityApplication.Service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping("/all")
    public String getAll(){
        return "Product Details";
    }
    @GetMapping("/allProductsDetails")
    public String getAllProductsDetails(){
        return "Product Details Information";
    }

    @GetMapping("/allProducts")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/Product/{PId}")
    public Optional<Product> getProductById(@PathVariable Integer PId){
        return productService.getById(PId);
    }

    @PostMapping("/createNewProduct")
    public Product createProduct(Product product){
        return productService.createProduct(product);
    }

    @DeleteMapping("/deleteAllUser")
    public void deleteAll(){
        productService.DeleteAll();
    }

    @DeleteMapping("/deleteById/{PId}")
    public void deleteById(@PathVariable Integer PId){
        productService.DeleteById(PId);
    }

}
