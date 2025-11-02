package com.snowmobile.price;

public class PlatinumPricePolicy implements PricePolicy {
    public double calculatePrice(double pricePerDay, int days) {
        return pricePerDay * days * 0.75;
    }
}
