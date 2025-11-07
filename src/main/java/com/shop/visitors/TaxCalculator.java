package com.shop.visitors;

import com.shop.products.Book;
import com.shop.products.Electronics;
import com.shop.products.Clothing;

public class TaxCalculator implements ProductVisitor {
    private double totalTax;

    public TaxCalculator() {
        this.totalTax = 0.0;
    }

    @Override
    public void visit(Book book) {
        double tax = book.getBasePrice() * 0.05; // 5% налог на книги
        totalTax += tax;
        System.out.println("🏛️ " + book.getName() + " налог: $" + tax);
    }

    @Override
    public void visit(Electronics electronics) {
        double tax = electronics.getBasePrice() * 0.10; // 10% налог на электронику
        totalTax += tax;
        System.out.println("🏛️ " + electronics.getName() + " налог: $" + tax);
    }

    @Override
    public void visit(Clothing clothing) {
        double tax = clothing.getBasePrice() * 0.08; // 8% налог на одежду
        totalTax += tax;
        System.out.println("🏛️ " + clothing.getName() + " налог: $" + tax);
    }

    public double getTotalTax() {
        return totalTax;
    }
}