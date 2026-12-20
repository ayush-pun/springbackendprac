package com.Ecom1.demo.Service;

import com.Ecom1.demo.Model.Product1;
import com.Ecom1.demo.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<Product1> getAllProduct(){
        return productRepo.findAll();
    }

    public Product1 addProduct(Product1 product1){
        return productRepo.save(product1);
    }

    public Product1 getProductById(int id){
        return productRepo.findById(id).orElse(new Product1(-1));
    }
}
