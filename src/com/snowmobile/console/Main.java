package com.snowmobile.console;

import com.snowmobile.members.Member;
import com.snowmobile.members.MemberRegistry;
import com.snowmobile.price.GoldPricePolicy;
import com.snowmobile.price.PlatinumPricePolicy;
import com.snowmobile.price.PricePolicy;
import com.snowmobile.price.SilverPricePolicy;
import com.snowmobile.service.MembershipService;
import com.snowmobile.service.RentalService;
import com.snowmobile.rental.*;

import java.util.Scanner;

public class Main {
    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);
        MemberRegistry memberRegistry = new MemberRegistry();
        MembershipService membershipService = new MembershipService(memberRegistry);
        Inventory inventory = new Inventory();
        RentalService rentalService = new RentalService();

        inventory.addItem(new TouringSnowmobile("Lynx Adventure", "ABC123",
                1700, "Ja, 2sits"));
        inventory.addItem(new DeepSnowSnowmobile("Ski-doo Freeride", "DEF456",
                3200, "146"));
        inventory.addItem(new UtilitySnowmobile("Lynx Commander", "GHI789",
                2000, "70L"));


        boolean running = true;
        System.out.println("~~~~~~~~SKOTERUTHYRNING~~~~~~~~");
        System.out.println("~~~~~~~~~MEDLEMSKLUBB~~~~~~~~~");

        while (running){
            System.out.println("\n-----Meny-----");
            System.out.println("1. För att lägga till en ny medlem");
            System.out.println("2. För att visa alla medlemmar");
            System.out.println("3. För att visa alla skotrar");
            System.out.println("4. För att hyra en skoter");
            System.out.println("5. För att visa medlemshistorik");
            System.out.println("6. För att visa de totala intäkterna");
            System.out.println("7. För att avsluta programmet!");
            System.out.print("Gör ditt val här, och tryck sedan enter: ");


            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    System.out.println("------------------------------------------");
                    System.out.println("Ange namn: ");
                    String name = scanner.nextLine();

                    System.out.println("Ange medlemsnivå --> Silver/Guld/Platinum: ");
                    String level = scanner.nextLine();

                    int id = memberRegistry.getAllMembers().size() + 1;
                    membershipService.registerMember(name, level, id);
                    System.out.println("Medlem tillagd med ID-nummer: " + id);
                    break;

                case 2:
                    memberRegistry.listMembers();
                    break;

                case 3:
                    inventory.listItems();
                    break;

                case 4:
                    System.out.println("Ange medlems-ID: ");
                    int memberId = scanner.nextInt();
                    scanner.nextLine();
                    Member member = memberRegistry.findMemberById(memberId);
                    if (member == null){
                        System.out.println("Ingen medlem med det ID-numret hittades..");
                        break;
                    }

                    System.out.println("Ange registreringsnumret eller modellbeteckning på den " +
                            "skoter som ska hyras ut: ");
                    String search = scanner.nextLine();
                    Item item = inventory.findItemByModel(search);
                    if(item == null){
                        item = inventory.findItemByLicencePlate(search);
                    }
                    if (item == null){
                        System.out.println("Tyvärr.. ingen skoter matchade med varken " +
                                "registreringsnumret eller modellbetecklingen som du angav..");
                    }

                    System.out.print("Hur många dagar ska personen hyra? ");
                    int days = scanner.nextInt();
                    scanner.nextLine();


                    PricePolicy policy;
                    switch (member.getLevel().toLowerCase()){
                        case "gold":
                            policy = new GoldPricePolicy();
                            break;
                        case "platinum":
                            policy = new PlatinumPricePolicy();
                            break;
                        default:
                            policy = new SilverPricePolicy();
                            break;
                    }

                    rentalService.createRental(member, item, days, policy);
                    break;


                case 5:
                    System.out.print("Ange medlems-ID för att visa medlemmens historik: " + "\n");
                    int showId = scanner.nextInt();
                    scanner.nextLine();

                    Member showMember = memberRegistry.findMemberById(showId);
                    if (showMember != null){
                        System.out.println(showMember.printInfo());
                    } else {
                        System.out.println("Tyvärr, ingen medlem hittades med det medlems-ID..");
                    }
                    break;

                case 6:
                    double income = rentalService.calcuateTotalIncome();
                    System.out.println("Totala intäkterna från alla bokningar: " + income + " kr");
                    break;


                case 7:
                    running = false;
                    System.out.println("Tack för denna gång! Avslutar programmet...");
                    break;

                default:
                    System.out.println("Felaktigt val, vänligen försök igen!");
            }
        }
        scanner.close();

    }
}
