package com.snowmobile.service;

import com.snowmobile.rental.Rental;
import com.snowmobile.members.Member;
import com.snowmobile.price.PricePolicy;
import com.snowmobile.rental.Item;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private List<Rental> rentals = new ArrayList<>();

    public Rental createRental(Member member, Item item, int days, PricePolicy policy){
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(days);

        Rental rental = new Rental(member, item, startDate, endDate, policy);
        rentals.add(rental);
        member.addRentaalToHistory(rental);
        System.out.println(rental.rentalInfo());
        return rental;
    }
    public void listRentals(){
        if (rentals.isEmpty()){
            System.out.println("Inga uthyrningarn har gjorts ännu..");
        } else{
            for (Rental r : rentals){
                System.out.println(r.rentalInfo());
            }
        }
    }

    public double calcuateTotalIncome(){
        double totalIncome = 0;

        for (Rental rental : rentals){
            totalIncome += rental.calculateTotalPrice(); //hämtar totalprid från varje bokning
        }
        return totalIncome;
    }
}
