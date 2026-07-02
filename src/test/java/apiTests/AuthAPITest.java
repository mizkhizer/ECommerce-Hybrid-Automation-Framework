package apiTests;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.AuthAPI;
import base.BaseAPI;
import io.restassured.response.Response;
import models.LoginRequest;
import utilities.DataProviderUtility;



public class AuthAPITest extends BaseAPI 
{	
	
	@Test(dataProvider = "loginData", dataProviderClass = DataProviderUtility.class)

		public void verifyLogin(String username,String password) 
		{

		    LoginRequest request = new LoginRequest();

		    request.setUsername(username);

		    request.setPassword(password);

		    
		    
		    // Call login API and get response
		    
		    AuthAPI authAPI = new AuthAPI();

		    Response response = authAPI.login(request);

		    response.then().log().all();

		    
		    // Validate response status code and check if the accessToken is present
		    
		    Assert.assertEquals(response.getStatusCode(),200);

		    Assert.assertTrue(response.asString().contains("accessToken"));
		            
		    
		    
		    
		    System.out.println("Username = " + username);
		    System.out.println("Password = " + password);
		}
    
    

}









