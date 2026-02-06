package api;

import base.BaseAPI;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateUserTest extends BaseAPI {

    @Test
    public void createUser() {
        given()
            .queryParam("name", "John")
            .queryParam("email", "john123@test.com")
            .queryParam("password", "12345")
        .when()
            .post("/createAccount")
        .then()
            .statusCode(200);
    }
}
