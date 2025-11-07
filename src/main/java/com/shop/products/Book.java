package com.shop.products;

import com.shop.visitors.ProductVisitor;

public class Book implements Product {
    private final String name;
    private final String author;
    private final double basePrice;

    public Book(String name, String author, double basePrice) {
        this.name = name;
        this.author = author;
        this.basePrice = basePrice;
    }

    @Override
    public void accept(ProductVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public double getBasePrice() {
        return basePrice;
    }

    @Override
    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }
}