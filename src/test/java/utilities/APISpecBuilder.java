package utilities;

import static io.restassured.http.ContentType.JSON;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;


@SuppressWarnings("unused")
public class APISpecBuilder 
{

    public static RequestSpecification getRequestSpecification() 
    {

        return new RequestSpecBuilder().setContentType(ContentType.JSON).build();

    }

}



