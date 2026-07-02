package models;

public class LoginResponse 
{
		
	private int id;
	private String username;
	private String email;
	private String accessToken;
	private String refreshToken;
	
	
	
	
	
	
	
	
	
	
	/**
	 * 
	 */
	private LoginResponse() {
		
	}










	
	/**
	 * @param id
	 * @param username
	 * @param email
	 * @param accessToken
	 * @param refreshToken
	 */
	private LoginResponse(int id, String username, String email, String accessToken, String refreshToken) 
	{
		this.id = id;
		this.username = username;
		this.email = email;
		this.accessToken = accessToken;
		this.refreshToken = refreshToken;
	}











	public int getId() {
		return id;
	}


	
	public void setId(int id) {
		this.id = id;
	}


	public String getUsername() {
		return username;
	}



	public void setUsername(String username) {
		this.username = username;
	}



	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getAccessToken() {
		return accessToken;
	}


	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}



	public String getRefreshToken() {
		return refreshToken;
	}

	
	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}
	
	

    
    
    
    
}




