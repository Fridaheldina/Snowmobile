package com.snowmobile.rental;

public class UtilitySnowmobile extends Item {
    private String cargoBoxSize;

    public UtilitySnowmobile(){
    }

    public UtilitySnowmobile(String model, String licencePlate, double pricePerDay, String cargoBoxSize){
        super(model, licencePlate, pricePerDay);
        this.cargoBoxSize = cargoBoxSize;
    }

    public String getCargoBoxSize() {
        return cargoBoxSize;
    }
    public void setCargoBoxSize(String cargoBoxSize) {
        this.cargoBoxSize = cargoBoxSize;
    }

    @Override
    public String printInfo(){
        return "Utilityskoter: " + getModel() + " , " + getLicencePlate() +
                " | Pris per dag: " + getpricePerDay() + " kr" + " | Lastboxens storlek: " + getCargoBoxSize();
    }
}
