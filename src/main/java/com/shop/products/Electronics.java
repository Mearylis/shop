package com.shop.products;

import com.shop.visitors.ProductVisitor;

public class Electronics implements Product {
    private final String name;
    private final String brand;
    private final double basePrice;

    public Electronics(String name, String brand, double basePrice) {
        this.name = name;
        this.brand = brand;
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

    public String getBrand() {
        return brand;
    }
}