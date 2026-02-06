package api;

import base.BaseAPI;
import io.restassured.response.Response;
import org.testng.annotations.Test;


public class GetBrandsTest extends BaseAPI {

    @Test
    public void getBrands() {
        Response response = request.get("/brandsList");
        response.then().statusCode(200);
    }
}
