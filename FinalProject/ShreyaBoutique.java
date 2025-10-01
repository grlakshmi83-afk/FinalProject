/**
 	Created By: Shreya Pingali
	Created On: 12/01/2023
	Final Project 
	Description : This is the shopping cart for Shreya pingali's Boutique.
	The purpose of this program is to simulate the shopping process by calculating the costs of the items
	and producing a receipt for the shopping trip of beauty products
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.InputMismatchException;	
import java.sql.Timestamp;
import java.text.SimpleDateFormat;

/**
 * This class is to create the main GUI for the shopping cart for Shreya's Boutique
 */
@SuppressWarnings("serial")
public class ShreyaBoutique extends JFrame implements ActionListener, ItemListener{

	
	/**
	 * @header panel elements
	 */
	JPanel contentPane = new JPanel();
	JPanel footerPane = new JPanel();
	JPanel prod1SubPanel = new JPanel();
	JPanel prod2SubPanel = new JPanel();
	JPanel prod3SubPanel = new JPanel();
	JLabel namePrompt = new JLabel("Name");
	JTextField nameField = new JTextField(20);
	JButton enter	= new JButton("Enter");
	PrintWriter outputFile = null;
	
	
	/*center panel elements*/
	//foundation elements
	String brand[] = {"MAC", "Loreal", "Nars", "Revlon", "Sephora", "Elf"};
	Integer    qty[] = {1,2,3};
	JCheckBox foundation 	= new JCheckBox("Foundation :$45", false);
	JComboBox<String> fc1,fc2,fc3,ec,ratec;
	JComboBox<Integer> fc4,bc4,ec4;
	
	//Blush elements
	JCheckBox blush 		= new JCheckBox("Blush :$25", false);
	JComboBox<String> bc1, bc2, bc3;
	
	//EyeLiner elements
	JTextField ecolorField = new JTextField(12);
	JCheckBox eyeliner 		= new JCheckBox("Eyeliner :$15", false);
	
	//Footer Panel Elements
	JButton order = new JButton("Place Order");
	JButton submit = new JButton("Submit");
	
	double total = 0.0;
	Foundation fp;
	Blush bl;
	Eyeliner el;
	
	
	
	/**
	 * Constructor to add the components to the JFrame
	 */
	public ShreyaBoutique() {
		//Set the JFrame GUI Window header and background color
		
		super("Shreya's Boutique");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	
		//Central Content Pane 
		 contentPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
	     contentPane.setLayout(new BorderLayout(5, 5));
	     contentPane.setBackground(new Color(255, 182, 193));
	     
	   //header Content Pane
	   JPanel headerPanel = new JPanel();
	   prod1SubPanel.setVisible(false);
	   footerPane.setVisible(false);
	   
	        
	   headerPanel.add(namePrompt);
	   headerPanel.add(nameField);
	   headerPanel.add(enter);
	   enter.addActionListener(this);
	   
	   contentPane.add(headerPanel, BorderLayout.PAGE_START);
       setContentPane(contentPane);
	   
	   /*JPanel imgPanel = new JPanel();     
	   try
	   {
		   imgPanel.add(new JLabel(new ImageIcon(getClass().getClassLoader().getResource("ShreyaBoutImage.jpg"))));
		   contentPane.add(imgPanel,BorderLayout.CENTER);
	   }
	   catch(Exception e)
	   {
		   System.out.print("Image is not avaialable");
	   }*/
	   
	}
	
	
	//Main method which initiates the object in the JFrame
	public static void main(String[] args) {
		ShreyaBoutique JAFrame = new ShreyaBoutique();
		JAFrame.setSize(500,500);
		JAFrame.setVisible(true);
		JAFrame.setLocationRelativeTo(null);
	
	}


	
	//Called when the products are selected. Fires the item changed event
	@Override
	public void itemStateChanged(ItemEvent e) {
		
		footerPane.setVisible(true);
		if(foundation.isSelected())prod1SubPanel.setVisible(true);
			else  prod1SubPanel.setVisible(false);
		if(blush.isSelected())	prod2SubPanel.setVisible(true);
		 	else  prod2SubPanel.setVisible(false);
		if(eyeliner.isSelected())	prod3SubPanel.setVisible(true);
	 		else  prod3SubPanel.setVisible(false);
		
		
	}

	/**
	 * This method is for button click events. Creates the class objects for the three classes(for products) and opens the receipt panel.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		
		//System.out.print(e.getActionCommand());
		if(e.getActionCommand() == "Enter") 
			openProductsPane();
		else if (e.getActionCommand() == "Place Order")
		{
			if(foundation.isSelected())
				fp = new Foundation("Foundation", fc3.getSelectedItem().toString(), 45, 
					fc1.getSelectedItem().toString(), fc2.getSelectedItem().toString(), fc4.getSelectedIndex()+1 );
			
			
			//@param : String name, String brand, double price, String color, String form, int quantity
			if(blush.isSelected())
				bl = new Blush("Blush", bc3.getSelectedItem().toString(), 25, 
						bc1.getSelectedItem().toString(), bc2.getSelectedItem().toString(), bc4.getSelectedIndex()+1 );
			
			//@param: String name, String brand, double price, String color, String style, int quantity
			//Exceptional Handling in case of empty textbox for color. Using JOptionPane
			if(eyeliner.isSelected())
			{
				try {
					el = new Eyeliner("EyeLiner", "MAC", 15, 
						 ecolorField.getText(), ec.getSelectedItem().toString(), ec4.getSelectedIndex()+1 );
				}
				catch(InputMismatchException ex) {
						JOptionPane.showMessageDialog(null, "Please enter a valid color", "ErrorMsg", JOptionPane.ERROR_MESSAGE);
						ecolorField.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
						return;
				}
			}
			openReceiptPane();
			//System.out.println(fp);
			//System.out.println(bl);
		}
		//when rating is submitted.
		else {
			writeToFile();
			JOptionPane.showMessageDialog(this, "Thank you for the rating", "Thank you", JOptionPane.PLAIN_MESSAGE);
			System.exit(0);
			
		}
		
		
		
	}
	
	//This method is invoked when the 'place order' button is clicked after selecting the options
		public void openReceiptPane()
		{
			getContentPane().removeAll();
			
			//Header part for the receipt panel
			JPanel introPanel = new JPanel();
			JLabel receiptPrompt1 = new JLabel("Thanks for your order " + nameField.getText()); 
			receiptPrompt1.setFont(new Font("Serif", Font.BOLD, 28));
			JLabel receiptPrompt2 = new JLabel("Here is your receipt :"); 
			introPanel.setBackground(new Color(255, 182, 193));
			introPanel.add(receiptPrompt1);
			introPanel.add(receiptPrompt2);
			introPanel.setPreferredSize(new Dimension(400, 70));
			contentPane.add(introPanel,BorderLayout.PAGE_START);
			
			//List the products in your receipt
			JTextArea jt = new JTextArea();
			jt.setEditable(false);
			
			double discount = 0.0;
			double salesTax = 0.0;
			jt.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
			 
			jt.setBackground(new Color(255, 182, 193));
			jt.setText("Product\tColor\tType\tBrand\tQty\tCost\n");
			jt.setText(jt.getText() + "---------\t-------\t------\t-------\t-----\t------\n");
			//jt.setFont(new Font("Serif", Font.ITALIC, 12));
			
			if(fp!=null) {
				total += fp.getPrice();
				jt.setText(jt.getText() + "Foundation\t" +  fc1.getSelectedItem().toString()
									+ "\t" + fc2.getSelectedItem().toString()
									+ "\t" + fc3.getSelectedItem().toString()
									+ "\t" + fc4.getSelectedItem().toString()
									+ " (1 @ $45)\t" + String.format("$%,.2f", fp.getPrice())+ "\n\n");
			}
			
			if(bl!=null) {
				total += bl.getPrice();
				jt.setText(jt.getText() + "Blush\t" +  bc1.getSelectedItem().toString()	
									+ "\t" + bc2.getSelectedItem().toString()
									+ "\t" + bc3.getSelectedItem().toString()
									+ "\t" + bc4.getSelectedItem().toString()
									+ " (1 @ $25)\t" + String.format("$%,.2f", bl.getPrice()) + "\n\n");
			}
			if(el!=null) {
				total += el.getPrice();
				jt.setText(jt.getText() + "EyeLiner\t"  + ecolorField.getText()
									+ "\t" + ec.getSelectedItem().toString()
									+ "\tMAC"
									+ "\t" + ec4.getSelectedItem().toString()
									+ " (1 @ $15)\t" + String.format("$%,.2f", el.getPrice()) + "\n\n");
			}
			jt.setText(jt.getText() + "\t\t\t\tSub Total\t:" + String.format("$%,.2f",total) + "\n");
			jt.setText(jt.getText() + "\t\t\t\t\t----------\t\n");
			discount = total * 0.10;
			total -= discount; 
			salesTax = total * 0.06;
			total += salesTax;
			jt.setText(jt.getText() + "\t\t\t\tDiscount (10%)\t:" + String.format("$%,.2f",discount) + "\n\n");
			jt.setText(jt.getText() + "\t\t\t\tSales Tax (6%)\t:" + String.format("$%,.2f",salesTax) + "\n");
			jt.setText(jt.getText() + "\t\t\t\t\t----------\n");
			jt.setText(jt.getText() + "\t\t\t\tTotal\t:" + String.format("$%,.2f",total) + "\n");
		
			JPanel receiptPanel = new JPanel();
			String ratingArray[]= new String[5];
			
			//loop through the rating array and assign it to the combo box.
			for(int i = 0; i < ratingArray.length; i++)
			{
				int j = i;
				ratingArray[i] = j+1 +" star";
			}
			ratec = new JComboBox<String>(ratingArray);
			
			receiptPanel.add(new JLabel("Please rate our services :"));
			receiptPanel.add(ratec);
			receiptPanel.add(submit);
			submit.addActionListener(this);
						
			contentPane.add(jt, BorderLayout.CENTER);
			contentPane.add(receiptPanel, BorderLayout.PAGE_END);
			
			setContentPane(contentPane);
		}
	
	private void writeToFile() {
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
  
		//Exception handling to catch the IO exception if the external file is not found.
		 try
			{
				outputFile = new PrintWriter(new FileWriter("ShreyaBoutiqueSales.txt",true));
				outputFile.println(nameField.getText()+
									"\t\t\t"+sdf.format(timestamp)+
									"\t\t"+String.format("$%,.2f",total)+
									"\t\t"+String.valueOf(ratec.getSelectedIndex()+1));
									
				
			}
			catch (IOException e) {
			    System.err.println("Caught IOException: " +  e.getMessage());
			                             
			}
				outputFile.close();
		
	}



	//This method is invoked when the enter button is clicked after entering the name
	public void openProductsPane()
	{
		//Header panel 
		getContentPane().removeAll();
		JPanel introPanel = new JPanel();
		JLabel welcomePrompt1 = new JLabel("Welcome to Shreya's Boutique, " + nameField.getText() + "! "); 
		JLabel welcomePrompt2 = new JLabel("Please select from the products below. We have a 10% discount sale. "); 
		introPanel.setBackground(new Color(255, 182, 193));
		introPanel.add(welcomePrompt1);
		introPanel.add(welcomePrompt2);
		introPanel.setPreferredSize(new Dimension(400, 50));
		contentPane.add(introPanel,BorderLayout.PAGE_START);
		
		
		
		//List the products
		JPanel centerPanel = new JPanel();
		
		//Product 1 Panel : Foundation 
		JPanel prod1Panel = new JPanel(new GridLayout(0, 1));
		prod1SubPanel.setLayout(new GridLayout(0,4,5,5));
		
		String skinColor[] = {"Black", "Brown", "Beige", "White"};
		String type[] 	= {"Matte", "Lumi", "Shein"};
			
		fc1 = new JComboBox<String>(skinColor);
		fc2 = new JComboBox<String>(type);
		fc3 = new JComboBox<String>(brand);
		fc4 = new JComboBox<Integer>(qty);
		
		prod1SubPanel.add(new JLabel("Skin Color: "));
		prod1SubPanel.add(fc1);
		prod1SubPanel.add(new JLabel("Type: "));
		prod1SubPanel.add(fc2);
		prod1SubPanel.add(new JLabel("Brand: "));
		prod1SubPanel.add(fc3);
		prod1SubPanel.add(new JLabel("qty: "));
		prod1SubPanel.add(fc4);
		
		
		
		prod1Panel.add(foundation);
		prod1Panel.add(prod1SubPanel);
		centerPanel.add(prod1Panel);
		
		
		//Product 2 Panel : Blush 
		JPanel prod2Panel = new JPanel(new GridLayout(0, 1));
	
		prod2SubPanel = new JPanel(new GridLayout(0,4,5,5));
		
			String color[] = {"Pink", "Peach", "Rose", "Red", "Crimson", "Berry"};
			String form[] = {"Powder","Liquid","Creame","Gel"};
			
			Integer    qty[] = {1,2,3};
			bc1 = new JComboBox<String>(color);
			bc2 = new JComboBox<String>(form);
			bc3 = new JComboBox<String>(brand);
			bc4 = new JComboBox<Integer>(qty);

			prod2SubPanel.add(new JLabel("Color: "));
			prod2SubPanel.add(bc1);
			prod2SubPanel.add(new JLabel("Form: "));
			prod2SubPanel.add(bc2);
			prod2SubPanel.add(new JLabel("Brand: "));
			prod2SubPanel.add(bc3);
			prod2SubPanel.add(new JLabel("qty: "));
			prod2SubPanel.add(bc4);
			prod2SubPanel.setVisible(false);
			prod2Panel.add(blush);
			prod2Panel.add(prod2SubPanel);
			centerPanel.add(prod2Panel);
		
		
		
		
		//Product 3 Panel :Eyeliner
		JPanel prod3Panel = new JPanel(new GridLayout(0, 1));
		prod3SubPanel = new JPanel(new FlowLayout());
		
		String linerStyle[] = {"Simple", "Classic", "Pinup", "Bold", "Luxe", "Drama", "Doubleup", "SoftSmoke", "Feline", "Basic", "Arabic", "Openwings"};
		ec = new JComboBox<String>(linerStyle);
		ec4 = new JComboBox<Integer>(qty);
		prod3SubPanel.add(new JLabel("Style: "));
		prod3SubPanel.add(ec);
		prod3SubPanel.add(new JLabel("qty: "));
		prod3SubPanel.add(ec4);
		prod3SubPanel.add(new JLabel("Color: "));
		prod3SubPanel.add(ecolorField);
		
		prod3Panel.add(eyeliner);
		prod3Panel.add(prod3SubPanel);
		
		prod3SubPanel.setVisible(false);
		centerPanel.add(prod3Panel);
	
		
		centerPanel.setBackground(new Color(255, 182, 193));
		centerPanel.setLayout(new GridLayout(0, 1, 5, 5));
		contentPane.add(centerPanel, BorderLayout.CENTER);
		
		
		//add the action event to the checkboxes
		foundation.addItemListener(this);
		blush.addItemListener(this);
		eyeliner.addItemListener(this);
		
		
		//Footer Panel  
		footerPane.add(order);
	     order.addActionListener(this);       
	     contentPane.add(footerPane, BorderLayout.PAGE_END);
		
		
		setContentPane(contentPane);
	}

}
