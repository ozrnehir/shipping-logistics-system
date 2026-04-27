package methods;


import java.util.*;

import distance.Distance;
import liquide.Item;
import tanks.Truck;

public class Calculation {
	
	private ArrayList<Item> items = new ArrayList<>();
	private ArrayList<Truck> assignedTrucks = new ArrayList<>();
	private Map<String,Integer> distances = new HashMap<>();
	private Distance distanceObj;

	public Calculation(Distance distanceObj) {
	    this.distanceObj = distanceObj;
	}
	
	
	public void addItem(Item item) { //using for add a item to the order
		items.add(item);
	}
	public double calculateTotalVolume() { //calculates the total volume of all products
		double total =0;
		for(Item item:items) {
			total += item.getVolumeInGallons();
		}
		return total;
	}
	public double calculateTotalWeight() { //calculates the total weight of all products
		double total =0;
		for(Item item: items) {
			total += item.calculateWeight();
		}
		return total;
	}
	public void bestShipping(double totalVolume) { //determines and lists the most suitable trucks
	    double largeTrk = new Truck("Large", 860, 52).calculateVolumeInGallons();
	    double mediumTrk = new Truck("Medium", 380, 40).calculateVolumeInGallons();
	    double smallTrk = new Truck("Small", 300, 24).calculateVolumeInGallons();
	    
	   
	    while (totalVolume > 0) { //assign suitable trucks based on volume
	        if (totalVolume >= largeTrk) {
	            assignedTrucks.add(new Truck("Large", 860, 52));
	            totalVolume -= largeTrk;
	        } else if (totalVolume >= mediumTrk) {
	            assignedTrucks.add(new Truck("Medium", 380, 40));
	            totalVolume -= mediumTrk;
	        } else {
	            assignedTrucks.add(new Truck("Small", 300, 24));
	            totalVolume -= smallTrk;
	        }
	    }
	}
	public double shippingPrice(String city) { //calculates total shipping cost
	    int distance = distanceObj.getDistance(city);
	    double total = 0.0;

	    for (Item item : items) {
	        double volume = item.getVolumeInGallons();
	        double roadCost = distance * 0.01 * volume;
	        double riskCost = roadCost * item.getRiskFactor();
	        total += roadCost + riskCost;
	    }
	    double returnCost = distance * 0.6; //truck return cost truck should be empty
	    total += returnCost;

	    return total;
	}
	public void printItem() { //prints item information
	    for (Item item : items) {
	        System.out.printf("Name: %s, Volume: %.2f gal, Weight: %.2f kg\n",
	            item.getName(), item.getVolumeInGallons(), item.calculateWeight());
	    }
	}
	    public void printTrucks() { //prints the types of assigned trucks
	    	    for (Truck truck : assignedTrucks) {
	    	    	System.out.println("- " + truck.getType());
	    	    }
	    }
	   public void printOrder(String city, int distanceKm, double totalCost) { //prints the overall summary of the order
		   System.out.printf("Destination: %s (%d km)\n", city, distanceKm);
	       System.out.printf("Total Cost: €%.2f\n", totalCost); 
		   
	   }

	 
	
}
