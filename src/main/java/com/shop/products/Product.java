package com.shop.products;

import com.shop.visitors.ProductVisitor;

public interface Product {
    void accept(ProductVisitor visitor);
    double getBasePrice();
    String getName();
}