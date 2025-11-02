package com.snowmobile.rental;

public abstract class Item {
    private String model;
    private String licencePlate;
    private double pricePerDay;

    public Item(){
    }

    public Item(String licencePlate, String model, double pricePerDay){
        this.licencePlate = licencePlate;
        this.model = model;
        this.pricePerDay = pricePerDay;
    }

    public String getLicencePlate() {
        return licencePlate;
    }
    public String getModel() {
        return model;
    }
    public double getpricePerDay() {
        return pricePerDay;
    }

    public String printInfo(){
        return "Skoter: " + model + " | Registreringsnummer: " + licencePlate +
                " | Pris per dag: " + pricePerDay + " kr";
    }
}
