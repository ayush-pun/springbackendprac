package com.Ecom1.demo.Controller;

import com.Ecom1.demo.Model.Product1;
import com.Ecom1.demo.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.io.IOException;
import java.util.List;

@RestController
public class ProductContoller {

    @Autowired
    private ProductService productService;
    
    
    @GetMapping("/products")
    @ResponseBody
    public ResponseEntity<List<Product1>> getAllProduct(){
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    @ResponseBody
    public ResponseEntity<Product1> getProductById(@PathVariable int id){
        Product1 product1 = productService.getProductById(id);
            if(product1.getId()>0) {
                return new ResponseEntity<>(product1, HttpStatus.OK);
            }
            else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product1 product1, @RequestPart MultipartFile imageFile) throws IOException {
        Product1 savedProduct = null;
        try{
            savedProduct = productService.addOrUpdateProduct(product1,imageFile);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        }catch (IOException e){
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteById(@PathVariable int id){
        Product1 product1 = productService.getProductById(id);
        if (product1.getId() > 1){
            productService.deleteProduct(id);
            return new ResponseEntity<>("product deleted",HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    //just for image
    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable int productId){
        Product1 product1 = productService.getProductById(productId);
        if(product1 != null){
            return new ResponseEntity<>(product1.getImageData(),HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id, @RequestPart Product1 product1, @RequestPart MultipartFile imageFile){
        try{
            Product1 updatedProduct = productService.addOrUpdateProduct(product1,imageFile);
            return new ResponseEntity<>("updated",HttpStatus.OK);
        } catch (IOException e) {
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product1>> searchProduct(@RequestParam String keyword){
        List<Product1> product1s = productService.searchProducts(keyword);
        System.out.println("serarchind with :" +keyword);
        return new ResponseEntity<>(product1s,HttpStatus.OK);

    }



}
