package distance;

import java.util.*;

public class Distance {
    private Map<String, Integer> distances;
    private List<String> cityList;

    public Distance() {
        distances = new HashMap<>();
        cityList = new ArrayList<>();
        
        //ı am adding city to the list
        cityList.add("Berlin");
        cityList.add("Munich");
        cityList.add("Leipzig");
        cityList.add("Dresden");
        cityList.add("Köln");
        cityList.add("Rome");
        cityList.add("Paris");
        cityList.add("Wien");
        cityList.add("Madrid");

        //ı am adding the distance of the cities to Hamburg
        distances.put("Berlin", 289);
        distances.put("Munich", 610);
        distances.put("Leipzig", 370);
        distances.put("Dresden", 380);
        distances.put("Köln", 430);
        distances.put("Rome", 1600);
        distances.put("Paris", 900);
        distances.put("Wien", 950);
        distances.put("Madrid", 2150);
    }

    public String selectCityFromList() { //ı am getting city name from customer
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select a destination city:");
        for (int i = 0; i < cityList.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, cityList.get(i));
        }
       

        System.out.print("Enter number: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); 

        if (choice >= 1 && choice <= cityList.size()) {
            return cityList.get(choice - 1);
        } else {
        	System.out.println("City not found. ");
            System.out.println("Enter city name manually: ");
            String choice2 = scanner.next();
            String newCity = scanner.nextLine();

            System.out.println("Enter distance from Hamburg to " + newCity + " in km: ");
            int dist = scanner.nextInt();
            scanner.nextLine();

            cityList.add(newCity);
            distances.put(newCity, dist);

            return newCity;
        }
    }
    public int getDistance(String city) { //ı am getting the distance
        if (distances.containsKey(city)) {
            return distances.get(city);
        } else {
            System.out.println("Distance for " + city + " not found.");
            Scanner scanner = new Scanner(System.in);
            int distance = scanner.nextInt();
            scanner.nextLine(); 
            distances.put(city, distance); 
            return distance;
            
        }
 
    }
}
