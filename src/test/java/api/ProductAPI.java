package api;

import static io.restassured.RestAssured.given;
import io.restassured.response.Response;
import utilities.APISpecBuilder;
import utilities.Endpoints;


public class ProductAPI 
{

    // Get All Products
    public Response getAllProducts()
    {

        return given().spec(APISpecBuilder.getRequestSpecification())
        		.log().all().when().get(Endpoints.PRODUCTS);

    }

    
    
    
    
    
    // Get Product By ID
    public Response getProductById(int productId) 
    {

        return given().spec(APISpecBuilder.getRequestSpecification())
        		.pathParam("id", productId).log().all().when().get(Endpoints.PRODUCT_BY_ID);

    }

    
    
    
    
    
    
    // Search Product
    public Response searchProduct(String keyword) 
    {

        return given().spec(APISpecBuilder.getRequestSpecification())
        	.queryParam("q", keyword).log().all().when().get(Endpoints.SEARCH_PRODUCTS);
    }
    
    
    
    
    
    
    
    // Products By Category
    public Response getProductsByCategory(String category) 
    {

        return given().spec(APISpecBuilder.getRequestSpecification())
        		.pathParam("category", category).log().all().when().get(Endpoints.PRODUCTS_BY_CATEGORY);
    }
    
    
    
    
    
    
    

}








