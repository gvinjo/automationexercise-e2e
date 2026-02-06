package api;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import base.BaseAPI;

public class GetAllProductsTest extends BaseAPI {

    @Test
    public void getAllProducts() {
        given()
        .when()
            .get("/productsList")
        .then()
            .statusCode(200);
    }
}

