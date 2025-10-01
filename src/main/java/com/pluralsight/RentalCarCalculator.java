package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalculator {
    public static void main(String[] args) {

        //call methods here

        //initializing imports
        Scanner scanner = new Scanner(System.in);

        //defining prices
        double carPrice = 29.99;
        double under25Surcharge = .30;
        double tollTag = 3.95;
        double gps = 2.95;
        double roadsideAssist = 3.95;


        //prompting for age
        System.out.printf("Please be mindful that if you are under 25 there will be a %.0f%% additional charge.\nWhat is your age? \n ", under25Surcharge *100 );
        int age = scanner.nextInt();

        scanner.nextLine();

        //prompting user for the pickup date & number of days
        System.out.println("When would you like to pick up the rental?(YYYY-MM-DD)");
        String PickUpDate = scanner.nextLine();

        System.out.println("How many days will you be renting?");
        int numDays = scanner.nextInt();

        //eating line
        scanner.nextLine();

        //asking if add-ons wanted
        System.out.println("Would you like add-ons for your rental? (Y/N)");
        String wantAddOns = scanner.nextLine().trim();

        String wantTag = "N";
        String wantGPS ="N";
        String wantRoadAssist ="N";

        if(wantAddOns.equalsIgnoreCase("Y")) {
            System.out.printf("Would you like an electrical toll tag for an additional %.2f per day? (Y or N)\n ", tollTag);
            wantTag = scanner.nextLine().trim();

            System.out.printf("Would you like the GPS add on for %.2f per day? (Y or N)\n", gps);
            wantGPS = scanner.nextLine().trim();

            System.out.printf("Would you like to add on roadside assistance for %.2f per day? (Y or N)\n ", roadsideAssist);
            wantRoadAssist = scanner.nextLine().trim();
        }
        //calling add on ttl & total
        double addOnttl = addOnCalculator(wantAddOns, tollTag, wantTag, gps, wantGPS, roadsideAssist, wantRoadAssist);
        double total = ttlCalculator(carPrice, numDays, age, under25Surcharge, addOnttl);

        System.out.printf("Your total will be %.2f", total);




    }

    //create methods here
    //calculator for add-ons total

    //method checks if the user wants add ons, if yes, it checks which add on they want individually and adds the price to the ttl
    public static double addOnCalculator(String wantAddOns, double tollTag,String wantTag,  double gps, String wantGPS, double roadsideAssist, String wantRoadAssist) {
       double addOnttl = 0;
       if(wantAddOns.equalsIgnoreCase("Y")) {
           if(wantTag.equalsIgnoreCase("Y")) {
               addOnttl += tollTag;
           } if(wantGPS.equalsIgnoreCase("Y")) {
               addOnttl += gps;
           } if(wantRoadAssist.equalsIgnoreCase("Y")) {
               addOnttl += roadsideAssist;
           }
       }
       return addOnttl;

    }


    public static double ttlCalculator(double carPrice, int numDays, int age, double under25Surcharge, double addOnttl) {
        double total = 0;
        if(age <= 25) {
            total = numDays * ((carPrice + (carPrice * under25Surcharge)) + addOnttl);
        } else
            total = numDays * (carPrice + addOnttl);
        return total;
    }
}



/*
steps
create main method
prompt user for
create method that calculates and displays:
a. basic car rental
b. options cost
c. underage driver surcharge
d. total cost


Step 2
prompt user for
a. pickup date (store as a string)
b. number of days for the rental
c. whether they want an electronic toll tag at $3.95/day (yes/no)
d. whether they want a GPS at $2.95/day (yes/no)
e. whether they want roadside assistance at $3.95/day (yes/no)
f. their current age

Calculate and display:
a. basic car rental
b. options cost
c. underage driver surcharge
d. total cost
The basic car rental is $29.99 per day. There is a 30% surcharge on the basic car
rental for drivers under 25. All taxes have already been incorporated into the
fees shown.

 */