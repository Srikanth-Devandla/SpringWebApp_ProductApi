package com.sri.springwebapp.service;


import com.sri.springwebapp.model.Product;
import com.sri.springwebapp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

//    List<Product> products = new ArrayList<>( Arrays.asList(new Product(101,"Vivo",15000),
//                                           new Product(102,"IPhone",50000),
//                                           new Product(103,"OnePlus",20000)));

    public List<Product> getProducts(){

        return productRepo.findAll();
    }

    public Product getProductById(int prodId) {
//        return products.stream()
//                .filter(prod-> prod.getProdId() == prodId)
//                .findFirst().orElse(new Product(0,"no items availabel",0));

        return productRepo.findById(prodId).orElse(new Product());
    }

    public Product create(Product prod) {

        return productRepo.save(prod);
    }

    public Product updateProduct(Product prod){
        return productRepo.save(prod);
    }

    public void deleteProduct(int prodId){
         productRepo.deleteById(prodId);
    }


}
