package com.snowmobile.price;

public class SilverPricePolicy implements PricePolicy {
   public double calculatePrice(double pricePerDay, int days){
       return pricePerDay * days;
    }
}
