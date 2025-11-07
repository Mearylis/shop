package com.shop.visitors;

import com.shop.products.Book;
import com.shop.products.Electronics;
import com.shop.products.Clothing;

public class DiscountApplier implements ProductVisitor {
    private double totalDiscount;
    private final String discountType;

    public DiscountApplier(String discountType) {
        this.discountType = discountType;
        this.totalDiscount = 0.0;
    }

    @Override
    public void visit(Book book) {
        double discount = book.getBasePrice() * 0.10; // 10% скидка на книги
        totalDiscount += discount;
        System.out.println("🎁 " + book.getName() + " скидка: $" + discount);
    }

    @Override
    public void visit(Electronics electronics) {
        double discount = electronics.getBasePrice() * 0.05; // 5% скидка на электронику
        totalDiscount += discount;
        System.out.println("🎁 " + electronics.getName() + " скидка: $" + discount);
    }

    @Override
    public void visit(Clothing clothing) {
        double discount = clothing.getBasePrice() * 0.15; // 15% скидка на одежду
        totalDiscount += discount;
        System.out.println("🎁 " + clothing.getName() + " скидка: $" + discount);
    }

    public double getTotalDiscount() {
        return totalDiscount;
    }
}