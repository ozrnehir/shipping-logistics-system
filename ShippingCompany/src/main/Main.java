package main;

import info.Info;
import liquide.Item;
import methods.Calculation;
import distance.Distance;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    	
       
        Info info = new Info("Elif Nehir Özer", "76695486", "Group B", "2025-06-04", 492);
        info.printMyInfo();

        
        Item[] products = { // ı am creating the items with density and risk factor
            new Item("Oxygen O2", 0, 1.1, 0.17),
            new Item("Hydrogen H2", 0, 0.34, 0.18),
            new Item("Nitrogen N2", 0, 3.06, 0.02),
            new Item("Propene", 0, 6.85, 0.20),
            new Item("Carbon Dioxide", 0, 4.16, 0.10),
            new Item("Methane", 0, 2.71, 0.18),
            new Item("Benzene Super E95", 0, 3.31, 0.20),
            new Item("Benzene Super", 0, 2.86, 0.20),
            new Item("Water", 0, 3.78, 0.0),
            new Item("Milk", 0, 3.9, 0.0)
        };

        Scanner scanner = new Scanner(System.in);
        System.out.println("Available Materials:"); // ı am asking the material
        for (int i = 0; i < products.length; i++) {
            System.out.printf("%d - %s\n", i + 1, products[i].getName());
        }

        System.out.print("Select a product (enter number): ");
        int choice = scanner.nextInt() -1;
        scanner.nextLine();
        
        while (choice < 0 || choice >= products.length) {
            System.out.println("This product is not available.");
            System.out.println("Please enter a valid product.");
            System.out.println("Select a product (enter number): ");
            choice = scanner.nextInt() - 1;
            scanner.nextLine();
        }
        System.out.print("Enter volume in gallons: "); //ı am asking that how many gallons costumer want
        double gallons = scanner.nextDouble();
        scanner.nextLine();

        Distance distanceObj = new Distance(); //this object keep distances from Hamburg to other cities
        String city = distanceObj.selectCityFromList(); //the city name entering by the user is assigned to the city variable 
        int distanceKm = distanceObj.getDistance(city); //you get the Km information of the selected city

      
        Item selected = new Item( //ı am creating a new item using the information of the product selected by the costumer
        		products[choice].getName(),
        		gallons, 
        		products[choice].getDensity(), 
        		products[choice].getRiskFactor());

        
        Calculation calc = new Calculation(distanceObj); //ı am creating an object from the Calculation class for calculation operations
        calc.addItem(selected);
        
     
        calc.bestShipping(calc.calculateTotalVolume()); //suitable transport combination is found
        double totalCost = calc.shippingPrice(city); // total cost is calculated

        //product information, truck information and order summary are printed
        calc.printItem();
        calc.printTrucks();
        calc.printOrder(city, distanceKm, totalCost);;
       
        
        
    }
}