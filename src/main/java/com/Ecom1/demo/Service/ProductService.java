package com.Ecom1.demo.Service;

import com.Ecom1.demo.Model.Product1;
import com.Ecom1.demo.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<Product1> getAllProducts(){
        return productRepo.findAll();
    }

    public Product1 addOrUpdateProduct(Product1 product1, MultipartFile imageFile) throws IOException {

        product1.setImageName(imageFile.getOriginalFilename());
        product1.setImageType(imageFile.getContentType());
        product1.setImageData(imageFile.getBytes());

        return productRepo.save(product1);
    }



    public Product1 getProductById(int id){
        return productRepo.findById(id).orElse(new Product1(-1));
    }

    public void deleteProduct(int id){
        productRepo.deleteById(id);
    }

    public List<Product1> searchProducts(String keyword){
        return productRepo.searchProducts(keyword);
    }

}
