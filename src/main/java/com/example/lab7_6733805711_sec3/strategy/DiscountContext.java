package com.example.lab7_6733805711_sec3.strategy;

public class DiscountContext {

    public double calculatePrice(double price, String discountType) {

        DiscountStrategy strategy;

        if ("STUDENT".equalsIgnoreCase(discountType)) {
            strategy = new StudentDiscountStrategy();

        } else if ("SEASONAL".equalsIgnoreCase(discountType)) {
            strategy = new SeasonalSaleStrategy();

        } else {
            strategy = new NoDiscountStrategy();
        }

        return strategy.calculatePrice(price);
    }
}
