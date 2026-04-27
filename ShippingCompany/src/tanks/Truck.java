package tanks;

import tanks.Vehicle;

public class Truck extends Vehicle { //ı used inheritance
	
	
	private double length;
	private double radius;
	 
	
	public Truck(String type, double length, double radius) {
		super(type);
		this.length = length;
		this.radius = radius;
	}




	public double getLength() {
		return length;
	}




	public double getRadius() {
		return radius;
	}




	@Override
	public double calculateVolumeInCubic() { //calculates the volume of the cylinder
		return  Math.PI*Math.pow(radius, 2)*length;
	}
    @Override
	public double calculateVolumeInGallons() { //volume calculation in gallons
		return calculateVolumeInCubic() / 231.0;
	}
	
		public void printTruckInfo() { //prints tanker information
		    System.out.println("*** Trucks Info ***");
		    System.out.println("Type    : " + type);
		    System.out.println("Length  : " + length + " inches");
		    System.out.println("Radius  : " + radius + " inches");
		    System.out.printf("Volume  : %.2f cubic inches\n", calculateVolumeInCubic());
		    System.out.printf("Volume  : %.2f gallons\n", calculateVolumeInGallons());
		    System.out.println("*****************");
		
		
	}

}
