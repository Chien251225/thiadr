package com.example.thiadr.model;

public class Place {
    private String name;
    private double rating;
    private String imageUrl;

    public Place(String name, double rating, String imageUrl) {
        this.name = name;
        this.rating = rating;
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public double getRating() {
        return rating;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
