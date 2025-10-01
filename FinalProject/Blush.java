/**
 	Created By: Shreya Pingali
	Created On: 12/01/2023
	Final Project 
	Description : This is the Blush child class. It contains the blush product related information.
	Foundation is a product
 */
public class Blush extends Product{
	private String color;
	private String form;
	private int quantity;
	
	public Blush(String name, String brand, double price) {
		
		super(name, brand, price);
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param name
	 * @param brand
	 * @param price
	 * @param type
	 * @param skinColor
	 * @param quantity
	 */
	public Blush(String name, String brand, double price, String color, String form, int quantity) {
		super(name, brand, price);
		this.color = color;
		this.form = form;
		this.quantity = quantity;
		setPrice(price);
	}
	
	@Override
	protected void setPrice(double price) {
		
		super.setPrice(this.quantity * this.getPrice());
		
		
	}

	@Override
	//toString method returns a string of all the class variables. It automatically gets called when the object is referenced
	public String toString() {
		return "Blush [form=" + form + ", brand = " + this.getBrand() + ", Color=" + color 
				+ ", quantity=" + quantity + ", price= $" + this.getPrice()+  "]";
	}

}
