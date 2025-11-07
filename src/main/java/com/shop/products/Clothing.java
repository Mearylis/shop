package com.shop.products;

import com.shop.visitors.ProductVisitor;

public class Clothing implements Product {
    private final String name;
    private final String size;
    private final double basePrice;

    public Clothing(String name, String size, double basePrice) {
        this.name = name;
        this.size = size;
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

    public String getSize() {
        return size;
    }
}