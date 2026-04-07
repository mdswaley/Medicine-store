package com.example.shoppingApplication.Entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;

@Embeddable
public class Rating {
    private double rate;
    private int count;
}
