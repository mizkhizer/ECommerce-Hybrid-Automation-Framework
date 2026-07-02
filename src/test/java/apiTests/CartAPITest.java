package apiTests;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.CartAPI;
import base.BaseAPI;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import models.Cart;
import models.CartProduct;

		

public class CartAPITest extends BaseAPI
{

    
		CartAPI cartAPI = new CartAPI();
		
		
		
		@Test(priority = 1)
	    public void verifyAddCart() 
		{

	        Cart cart = new Cart();

	        cart.setUserId(1);

	        List<CartProduct> products = new ArrayList<>();

	        products.add(new CartProduct(1, 2));

	        cart.setProducts(products);

	        Response response = cartAPI.addToCart(cart);

	        response.then().log().all();

	        Assert.assertEquals(response.getStatusCode(), 201);
	    }
    
    
    
		
    
    
		@Test(priority = 2)
	    public void verifyGetCart() {

	        Response response = cartAPI.getCartById(1);

	        response.then().log().all();

	        Assert.assertEquals(response.getStatusCode(), 200);

	        JsonPath json = response.jsonPath();

	        System.out.println("User ID : " + json.getInt("userId"));
	    }
		
		
		

}








