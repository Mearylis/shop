package com.shop.visitors;

import com.shop.products.Book;
import com.shop.products.Electronics;
import com.shop.products.Clothing;

public interface ProductVisitor {
    void visit(Book book);
    void visit(Electronics electronics);
    void visit(Clothing clothing);
}