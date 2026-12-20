package com.Ecom1.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Product1 {
    @id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String brand;
    private String description;
    private String price;
    private String Category;
    private String available;
    private String releaseDate;
    private String stockQuantity;
    private String imageName;
    private String imageType;
    private byte[] imageData;

    public Product1(int i) {
    this.id = id;
    }
}
