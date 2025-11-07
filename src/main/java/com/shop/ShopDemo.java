package com.shop;

import com.shop.products.*;
import com.shop.visitors.*;

import java.util.Arrays;
import java.util.List;

public class ShopDemo {
    public void run() {
        System.out.println("Product Management System\n");

        List<Product> products = Arrays.asList(
                new Book("Clean Code", "Robert Martin", 45.00),
                new Electronics("iPhone 15", "Apple", 999.00),
                new Clothing("T-Shirt", "M", 25.00)
        );

        demonstrateVisitors(products);
    }

    private void demonstrateVisitors(List<Product> products) {
        System.out.println("=== Price Calculation ===");
        PriceCalculator priceCalc = new PriceCalculator();
        products.forEach(p -> p.accept(priceCalc));
        System.out.printf("Total: $%.2f%n%n", priceCalc.getTotalPrice());

        System.out.println("=== Discount Application ===");
        DiscountApplier discount = new DiscountApplier("seasonal");
        products.forEach(p -> p.accept(discount));
        System.out.printf("Total discount: $%.2f%n%n", discount.getTotalDiscount());

        System.out.println("=== Tax Calculation ===");
        TaxCalculator taxCalc = new TaxCalculator();
        products.forEach(p -> p.accept(taxCalc));
        System.out.printf("Total tax: $%.2f%n", taxCalc.getTotalTax());
    }
}