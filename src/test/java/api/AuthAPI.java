package api;

import static io.restassured.RestAssured.given;
import io.restassured.response.Response;
import models.LoginRequest;
import utilities.APISpecBuilder;
import utilities.Endpoints;


public class AuthAPI 
{

    public Response login(LoginRequest request) 
    {

        return given().spec(APISpecBuilder.getRequestSpecification())
        		.body(request).log().all().when().post(Endpoints.LOGIN);

    }

}


