package liquide;

public class Item {
	
	private String name;
	private double volumeInGallons;
	private double density;
	private double riskFactor;
	
	
	public Item(String name, double volumeInGallons, double density, double riskFactor) {
		this.name = name;
		this.volumeInGallons = volumeInGallons;
		this.density = density;
		this.riskFactor = riskFactor;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public double getVolumeInGallons() {
		return volumeInGallons;
	}



	public void setVolumeInGallons(double volumeInGallons) {
		this.volumeInGallons = volumeInGallons;
	}



	public double getDensity() {
		return density;
	}



	public void setDensity(double density) {
		this.density = density;
	}



	public double getRiskFactor() {
		return riskFactor;
	}



	public void setRiskFactor(double riskFactor) {
		this.riskFactor = riskFactor;
	}
	
  
	public double calculateVolume() { // ı am calculating the volume 
		return volumeInGallons * 0.00378541;
	}
	public double calculateWeight() { // ı am calculating the weight with density
		return volumeInGallons * density;
	}
	
	public void printItemInfo() { //ı am printing the item informations
	    System.out.printf("Name: %s, Volume: %.2f gal, Weight: %.2f kg\n",
	        name, volumeInGallons, calculateWeight());
	}
	
}
	

	

