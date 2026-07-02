package apiTests;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.ProductAPI;
import base.BaseAPI;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;



public class ProductAPITest extends BaseAPI 
{

	ProductAPI productAPI = new ProductAPI();
	
	
	@Test(priority = 1)
    public void verifyGetAllProducts() 
	{
		Response response = productAPI.getAllProducts();

        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        JsonPath json = response.jsonPath();

        int total = json.getInt("total");

        System.out.println("Total Products : " + total);

        Assert.assertTrue(total > 0);
    }
    
    
    
    
	@Test(priority = 2)
    public void verifyProductById() 
	{
		Response response = productAPI.getProductById(1);

        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        JsonPath json = response.jsonPath();

        System.out.println("Title : " + json.getString("title"));

        Assert.assertEquals(json.getInt("id"), 1);
    }
    
    
	

	
	
	
	@Test(priority = 3)
    public void verifySearchProduct() 
	{
		Response response = productAPI.searchProduct("phone");

        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        JsonPath json = response.jsonPath();

        System.out.println("Products Found : " + json.getInt("total"));

        Assert.assertTrue(json.getInt("total") > 0);
    }
	
	
	
	
	
	
	
	@Test(priority = 4)
    public void verifyProductsByCategory() {

        Response response = productAPI.getProductsByCategory("smartphones");

        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        JsonPath json = response.jsonPath();

        System.out.println("Category Products : " + json.getInt("total"));

        Assert.assertTrue(json.getInt("total") > 0);
    }
    
    
	
	
    
}







