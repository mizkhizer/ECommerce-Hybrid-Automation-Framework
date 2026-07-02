package utilities;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;


public class APIResponseSpecBuilder 
{

    public static ResponseSpecification getResponseSpecification() 
    {

        return new ResponseSpecBuilder().expectStatusCode(200).build();

    }

}



