package apiTests;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.ProductAPI;
import io.restassured.response.Response;
import utilities.DataProviderUtility;

public class ProductSearchAPITest 
{

    ProductAPI productAPI = new ProductAPI();

    @Test(dataProvider = "productSearchData", dataProviderClass = DataProviderUtility.class)

    public void verifySearchProduct(String keyword) 
    {

        Response response =  productAPI.searchProduct(keyword);

        Assert.assertEquals(response.getStatusCode(), 200);

        System.out.println("Searching: " + keyword);
    }
    
    
    	
}






