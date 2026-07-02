package api;

import static io.restassured.RestAssured.given;
import io.restassured.response.Response;
import models.Cart;
import utilities.APISpecBuilder;
import utilities.Endpoints;



public class CartAPI 
{

	// Add Cart
    public Response addToCart(Cart cart) 
    {

    	return given().spec(APISpecBuilder.getRequestSpecification())
                .body(cart).log().all().when().post(Endpoints.CART);
        
    }
    
    	
    
    
    
    // Get Cart
    public Response getCartById(int id) 
    {

    	return given().spec(APISpecBuilder.getRequestSpecification())
			   .pathParam("id", id).log().all().when().get(Endpoints.CART_BY_ID);
    }
    
    
    
    
    
    
 // Update Cart
    public Response updateCart(int id, Cart cart) {

        return given().spec(APISpecBuilder.getRequestSpecification())
        		.pathParam("id", id).body(cart).log().all().when().put(Endpoints.CART_BY_ID);
    }
    
    
    
    
    
}







