package com.snowmobile.rental;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item){
        items.add(item);
    }
    public void listItems(){
        if (items.isEmpty()){
            System.out.println("Tyvärr.. Inga skotrar finns i lager..");
            return;
        }
        for (Item i: items){
            System.out.println(i.printInfo());
        }
    }
    public Item findItemByModel(String model){
        for (Item i : items){
            if (i.getModel().equalsIgnoreCase(model)){
                return i;
            }
        }
        return null;
    }

    public Item findItemByLicencePlate(String licencePlate){
        for (Item i : items){
            if (i.getLicencePlate().equalsIgnoreCase(licencePlate)) {
                return i;
            }
        }
        return null;
    }

}
