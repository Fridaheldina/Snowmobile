package com.snowmobile.price;

public class GoldPricePolicy implements PricePolicy {
    public double calculatePrice(double pricePerDay, int days) {
        return pricePerDay * days * 0.85;
    }
}
