/**
 	Created By: Shreya Pingali
	Created On: 12/01/2023
	Final Project 
	Description : This is the product parent class. It contains all general product related information
 */
public class Product {
	private String name;
	private String brand;
	private double price;
	/**
	 * @param name
	 * @param brand
	 * @param price
	 */
	public Product(String name, String brand, double price) {
		
		this.name = name;
		this.brand = brand;
		this.price = price;
	}

	public Product(String name, double price) {
		
		this.name = name;
		this.price = price;
	}
	
	public Product() {
		
		this.name = "";
		this.brand = "MAC";
		this.price = 0.0;
	}
	
	/**
	 * @return the brand
	 */
	public String getBrand() {
		return brand;
	}

	/**
	 * @param brand the brand to set
	 */
	protected void setBrand(String brand) {
		this.brand = brand;
	}

	/**
	 * @return the price
	 */
	protected double getPrice() {
		return price;
	}

	/**
	 * @param price the price to set
	 */
	protected void setPrice(double price) {
		this.price = price;
	}

	/*public Product(String name, String brand) {
		
		this.name = name;
		this.brand = brand;
		
	}*/
	//toString method returns a string of all the class variables. It automatically gets called when the object is referenced
	@Override
	public String toString() {
		return "Product [name=" + name + ", brand=" + brand + ", price= $" + price + "]";
	}
	
}
