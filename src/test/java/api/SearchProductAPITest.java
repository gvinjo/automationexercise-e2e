package api;

import base.BaseAPI;
import org.testng.annotations.Test;

public class SearchProductAPITest extends BaseAPI {

    @Test
    public void searchProduct() {
        request
            .param("search_product", "top")
            .post("/searchProduct")
            .then()
            .statusCode(200);
    }
}
