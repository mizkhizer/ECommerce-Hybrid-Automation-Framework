package models;

public class Product {

	private int productId;
    private String productName;
    private String description;
    private double price;
    private String category;
    private int quantity;
    
    
    
    
    
    
    // Default constructor
	/**
	 * 
	 */
	public Product() {
		
	}






	// Parameterized constructor
	/**
	 * @param productId
	 * @param productName
	 * @param description
	 * @param price
	 * @param category
	 * @param quantity
	 */
	public Product(int productId, String productName, String description, double price, String category, int quantity) 
	{
		this.productId = productId;
		this.productName = productName;
		this.description = description;
		this.price = price;
		this.category = category;
		this.quantity = quantity;
	}





	
	
	
	
	// Getter Setter ()

	public int getProductId() {
		return productId;
	}



	public void setProductId(int productId) {
		this.productId = productId;
	}


	public String getProductName() {
		return productName;
	}


	
	public void setProductName(String productName) {
		this.productName = productName;
	}



	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public double getPrice() {
		return price;
	}


	public void setPrice(double price) {
		this.price = price;
	}



	public String getCategory() {
		return category;
	}



	public void setCategory(String category) {
		this.category = category;
	}

	
	public int getQuantity() {
		return quantity;
	}


	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
    
    
    
    
    
    
    
    
}
