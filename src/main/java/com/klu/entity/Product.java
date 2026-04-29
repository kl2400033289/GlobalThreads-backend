package com.klu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Basic fields
    private String title;
    private String description;
    private String imageUrl;
    private String category;

    private Double price;
    private Double rating;

    // 🔥 New fields (for your UI)
    private String gender;          // men / women
    private String sizes;           // "XS,S,M,L,XL"
    
    @Column(length = 2000)
    private String productStory;    // long description
    
    private Integer reviewsCount;   // number of reviews

    // ✅ Default constructor
    public Product() {}

    // ✅ Parameterized constructor
    public Product(Long id, String title, String description, String imageUrl,
                   String category, Double price, Double rating,
                   String gender, String sizes, String productStory, Integer reviewsCount) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.category = category;
        this.price = price;
        this.rating = rating;
        this.gender = gender;
        this.sizes = sizes;
        this.productStory = productStory;
        this.reviewsCount = reviewsCount;
    }

    // ✅ GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSizes() {
        return sizes;
    }

    public void setSizes(String sizes) {
        this.sizes = sizes;
    }

    public String getProductStory() {
        return productStory;
    }

    public void setProductStory(String productStory) {
        this.productStory = productStory;
    }

    public Integer getReviewsCount() {
        return reviewsCount;
    }

    public void setReviewsCount(Integer reviewsCount) {
        this.reviewsCount = reviewsCount;
    }
}