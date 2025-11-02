package com.snowmobile.members;

import com.snowmobile.rental.Rental;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private int id;
    private String name;
    private String level;
    private int totalRentals;
    private List<Rental> rentalHistory = new ArrayList<>();

    public Member(){
    }

    public Member(int id, String name, String level){
        this.id = id;
        this.name = name;
        this.level = level;
        this.totalRentals = 0;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getLevel() {
        return level;
    }

    public void increaseRentals(){
        totalRentals++;
    }

    public void addRentaalToHistory(Rental rental){
        rentalHistory.add(rental);
        increaseRentals();
    }

    public List<Rental> getRentalHistory(){
        return rentalHistory;
    }

    public String printInfo(){
        return "Medlem: " + name + " | ID-nummer: " + id + " | Medlemsnivå: " + level +
                " | Totala hyoror: " + totalRentals;
    }
}
