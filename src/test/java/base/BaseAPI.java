package base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public class BaseAPI {

    protected RequestSpecification request;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://automationexercise.com/api";
        request = RestAssured
                .given()
                .header("Content-Type", "application/x-www-form-urlencoded");
    }
}
