package com.example.shoppingApplication.DTO;

import com.example.shoppingApplication.Entity.Rating;
import jakarta.persistence.Embedded;

public class ShopDTO {
    private Long id;
    private String title;
    private double price;
    private String description;
    private String category;
    private String image;

    @Embedded
    private Rating rating;
}
