package com.shop.visitors;

import com.shop.products.Book;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PriceCalculatorTest {
    @Test
    void testBookPriceCalculation() {
        Book book = new Book("Test Book", "Author", 100.00);
        PriceCalculator calculator = new PriceCalculator();

        book.accept(calculator);

        assertEquals(108.00, calculator.getTotalPrice(), 0.01);
    }

    @Test
    void testMultipleProducts() {
        Book book = new Book("Book", "Author", 50.00);
        PriceCalculator calculator = new PriceCalculator();

        book.accept(calculator);
        book.accept(calculator); // Добавляем второй раз

        assertEquals(108.00, calculator.getTotalPrice(), 0.01);
    }
}