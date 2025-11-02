package com.snowmobile.rental;

public class DeepSnowSnowmobile extends Item {
    private String trackLength;

    public DeepSnowSnowmobile(){
    }

    public DeepSnowSnowmobile (String model, String licencePlate, double pricePerDay, String trackLength){
        super(model, licencePlate, pricePerDay);
        this.trackLength = trackLength;
    }

    public String getTrackLength() {
        return trackLength;
    }
    public void setTrackLength(String trackLength) {
        this.trackLength = trackLength;
    }

    @Override
    public String printInfo(){
        return "Lössnöskoter: " + getModel() + " , " + getLicencePlate() +
                " | Pris per dag: " + getpricePerDay() + " kr" + " | Längd: " + getTrackLength();
    }
}
