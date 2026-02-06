package api;

import base.BaseAPI;
import org.testng.annotations.Test;

public class GetAllProductsNegativeTest extends BaseAPI {

    @Test
    public void invalidMethod() {
        request
            .post("/productsList")
            .then()
            .statusCode(405);
    }
}
