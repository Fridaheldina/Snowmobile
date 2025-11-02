package com.snowmobile.rental;

public class TouringSnowmobile extends Item {
    private String passengerSeat;

    public TouringSnowmobile(){
    }

    public TouringSnowmobile(String model, String licencePlate, double pricePerDay, String passengerSeat){
        super(model, licencePlate, pricePerDay);
        this.passengerSeat = passengerSeat;
    }

    public String getPassengerSeat() {
        return passengerSeat;
    }
    public void setPassengerSeat(String passengerSeat) {
        this.passengerSeat = passengerSeat;
    }

    @Override
    public String printInfo(){
        return "Touringskoter: " + getModel() + " , " + getLicencePlate() +
                " | Pris per dag: " + getpricePerDay() + " kr" + " | Dubbeldyna: " + getPassengerSeat();
    }
}
