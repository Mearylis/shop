package com.shop.visitors;

import com.shop.products.Book;
import com.shop.products.Electronics;
import com.shop.products.Clothing;

public class PriceCalculator implements ProductVisitor {
    private double totalPrice;

    public PriceCalculator() {
        this.totalPrice = 0.0;
    }

    @Override
    public void visit(Book book) {
        double price = book.getBasePrice() * 1.08;
        totalPrice += price;
        System.out.println("📚 " + book.getName() + ": $" + price);
    }

    @Override
    public void visit(Electronics electronics) {
        double price = electronics.getBasePrice() * 1.15;
        totalPrice += price;
        System.out.println("📱 " + electronics.getName() + ": $" + price);
    }

    @Override
    public void visit(Clothing clothing) {
        double price = clothing.getBasePrice() * 1.10;
        totalPrice += price;
        System.out.println("👕 " + clothing.getName() + ": $" + price);
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}