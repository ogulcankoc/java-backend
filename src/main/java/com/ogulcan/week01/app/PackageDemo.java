package com.ogulcan.week01.app;

import com.ogulcan.week01.domain.Product;

public class PackageDemo {

    public static void main(String[] args) {

        Product product = new Product();
        double discountedPrice = product.getDiscountedPrice(100);
        System.out.println(discountedPrice);

        // Package-private members in domain are not accessible from app


    }

}
