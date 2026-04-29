package com.sri.springwebapp.controller;

import com.sri.springwebapp.model.Product;
import com.sri.springwebapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService prodService;

    @GetMapping("/products")
    public List<Product> getProduct() {
        return prodService.getProducts();
    }

    @GetMapping("/product/{prodId}")
    public Product getProductById(@PathVariable int prodId) throws Exception {
        return prodService.getProductById(prodId);
    }

    @PostMapping("/product")
    public String createProduct(@RequestBody Product prod) {
       // System.out.println(prod);
       prodService.create(prod);
        return "Product Created Successfully..!";
    }

    @PutMapping("/product")
    public String updateProduct(@RequestBody Product prod){
        prodService.updateProduct(prod);
        return "Product Updated Successfully..!";
    }

    @DeleteMapping("/product/{prodId}")
    public String deleteProduct(@PathVariable int prodId){
        prodService.deleteProduct(prodId);
        return "Product Deleted Successfully";
    }
}
