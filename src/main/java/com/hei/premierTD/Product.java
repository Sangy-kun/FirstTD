package com.hei.premierTD;

import java.time.Instant;

public class Product {
    private final int id;
    private final String name;
    private final double price;
    private final Instant creationDatetime;
    private final Category category;

    public Product(int id, String name, double price, Instant creationDatetime, Category category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.creationDatetime = creationDatetime;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public Instant getCreationDatetime() {
        return creationDatetime;
    }

    public Category getCategory() {
        return category;
    }

    public String getCategoryName() {
        return category != null ? category.getName() : null;
    }

    @Override
    public String toString() {
        return String.format("%d | %-25s | %8.2f € | %s", id, name, price, getCategoryName());
    }
}
