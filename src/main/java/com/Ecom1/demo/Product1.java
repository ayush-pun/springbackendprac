package com.Ecom1.demo;

import jakarta.persistence.Entity;

@Entity
public class Product1 {
    @id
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
}
