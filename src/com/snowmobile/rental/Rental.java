package com.snowmobile.rental;

import com.snowmobile.members.Member;
import com.snowmobile.price.PricePolicy;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    private Member member;
    private Item item;
    private LocalDate startDate;
    private LocalDate endDate;
    private PricePolicy policy;

    public Rental(){
    }

    public Rental(Member member, Item item, LocalDate startDate, LocalDate endDate, PricePolicy policy){
        this.member = member;
        this.item = item;
        this.startDate = startDate;
        this.endDate = endDate;
        this.policy = policy;
    }

    public Member getMember() {
        return member;
    }
    public Item getItem() {
        return item;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public PricePolicy getPolicy() {
        return policy;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String rentalInfo(){
        //kontrollera att inga fält är null
        if (member == null || item == null || startDate == null || endDate == null || policy == null){
            return "Hyesinformationen är ofullständig...";
        }


        long days = calculateDays();
        if (days<=0){
            return "Hyrestiden måste vara minst 1 dag lång..";
        }

        double totalPrice = calculateTotalPrice();
        return "~~~~~~~~~~~~~~~BOKNINGSBEKRÄFTELSE~~~~~~~~~~~~~~~\n" + "Kund: " + member.getName() + "\n" +
                "Medlemsnivå: " + member.getLevel() + "\n" +  "Skoter: " + item.getModel() + "\n" +
                "Registreringsnummer: " + item.getLicencePlate() + "\n" + "Hyresperiod: " + days +
                " dagar\n" + "Startdatum: " + startDate + "\n" + "Slutdatum: " + endDate + "\n" + "Totalpris: " +
                "" + totalPrice + "kr\n" + "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~";
    }
    public long calculateDays(){
        return ChronoUnit.DAYS.between(startDate, endDate);
    }
    public double calculateTotalPrice(){
        long days = calculateDays();
        return policy.calculatePrice(item.getpricePerDay(), (int) days);
    }
    public String rentalSummary(){
        long days = calculateDays();
        double totalPrice = calculateTotalPrice();
        return item.getModel() + " " + item.getLicencePlate() + " (" + days + " dagar, " +
                startDate + " till " + endDate + " ) - " + totalPrice + " kr";

    }

}


