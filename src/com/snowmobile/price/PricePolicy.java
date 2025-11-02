package com.snowmobile.price;

public interface PricePolicy {
    double calculatePrice (double pricePerDay, int days);
}
