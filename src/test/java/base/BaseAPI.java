package base;

import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;
import utilities.ConfigReader;

public class BaseAPI 
{

    @BeforeClass
    public void setupAPI() 
    {

        RestAssured.baseURI =  ConfigReader.getProperty("baseURI");
               
    }

}



