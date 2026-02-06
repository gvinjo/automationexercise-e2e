package api;

import base.BaseAPI;
import org.testng.annotations.Test;

public class VerifyLoginAPITest extends BaseAPI {

    @Test
    public void verifyLogin() {
        request
            .param("email", "test@mail.com")
            .param("password", "test123")
            .post("/verifyLogin")
            .then()
            .statusCode(200);
    }
}

