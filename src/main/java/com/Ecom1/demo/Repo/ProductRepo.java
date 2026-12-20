package com.Ecom1.demo.Repo;

import com.Ecom1.demo.Model.Product1;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product1, Integer> {

}
