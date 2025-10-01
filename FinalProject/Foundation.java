/**
 	Created By: Shreya Pingali
	Created On: 12/01/2023
	Final Project 
	Description : This is the Foundation child class. It contains the foundation product related information.
	Foundation is a product
 */
public class Foundation extends Product{
	private String skinColor;
	private String type;
	private int quantity;
	
	public Foundation(String name, String brand, double price) {
		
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
	public Foundation(String name, String brand, double price, String skinColor, String type, int quantity) {
		super(name, brand, price);
		this.type = type;
		this.skinColor = skinColor;
		this.quantity = quantity;
		setPrice(price);
	}
	
	@Override
	protected void setPrice(double price) {
		
		super.setPrice(this.quantity * this.getPrice());
		
		
	}

	@Override
	public String toString() {
		return "Foundation [type=" + type + ", brand = " + this.getBrand() + ", skinColor=" + skinColor 
				+ ", quantity=" + quantity + ", price= $" + this.getPrice()+  "]";
	}

}
