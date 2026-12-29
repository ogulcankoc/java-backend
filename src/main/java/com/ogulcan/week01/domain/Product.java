package com.ogulcan.week01.domain;

public class Product {

    public double getDiscountedPrice(double price) {
        DiscountCalculator calculator = new DiscountCalculator();
        return calculator.applyDiscount(price);
    }


    int getInternalStockCode() {
        return 5;
    }
}

