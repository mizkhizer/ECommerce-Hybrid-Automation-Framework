package models;

public class User 
{
	
	private int id;

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private String phone;

    
    
    
    
    
    
    // Default constructor
    public User() 
    {
    	
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
	
    // Parameterized constructor
	/**
	 * @param id
	 * @param firstName
	 * @param lastName
	 * @param email
	 * @param password
	 * @param phone
	 */
	public User(int id, String firstName, String lastName, String email, String password, String phone) 
	{
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.phone = phone;
	}







	// Getter Setter ()
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

}














