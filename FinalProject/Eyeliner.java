import java.util.InputMismatchException;

/**
 	Created By: Shreya Pingali
	Created On: 12/01/2023
	Final Project 
	Description : This is the Eyeliner product child class. This extends from the parent product class.
	This class also throws an exception when the text box for color is not filled.
	
 */
public class Eyeliner extends Product{
	private String color;
	private String style;
	private int quantity;
	
	public Eyeliner(String name, String color, double price) throws InputMismatchException{
		
		super(name, price);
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
	public Eyeliner(String name, String brand, double price, String color, String style, int quantity) throws InputMismatchException{
		super(name, brand,  price);
		
		//checks if the color field is blank if it is throws the mismatch exception.
		if(color.isBlank())
			throw new InputMismatchException();
		else
			this.color = color;
		this.setStyle(style);
		this.quantity = quantity;
		setPrice(price);
	}
	
	/**
	 * @return the style
	 */
	public String getStyle() {
		return style;
	}

	/**
	 * @param style the style to set
	 */
	public void setStyle(String style) {
		this.style = style;
	}

	@Override
	protected void setPrice(double price) {
		
		super.setPrice(this.quantity * this.getPrice());
		
		
	}

	//toString method returns a string of all the class variables. It automatically gets called when the object is referenced
	@Override
	public String toString() {
		return "EyeLiner [Style=" + style + ", brand = " + this.getBrand() + ", Color=" + color 
				+ ", quantity=" + quantity + ", price= $" + this.getPrice()+  "]";
	}

}
