package com.example.lab7_6733805711_sec3.strategy;

public class StudentDiscountStrategy implements DiscountStrategy {

    @Override
    public double calculatePrice(double price) {
        return price * 0.90;
    }
    
}