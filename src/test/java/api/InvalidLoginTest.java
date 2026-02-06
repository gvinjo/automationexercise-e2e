package api;

import base.BaseAPI;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseAPI {

    @Test
    public void invalidLogin() {
        request
            .param("email", "wrong@mail.com")
            .param("password", "wrong")
            .post("/verifyLogin")
            .then()
            .statusCode(200);
    }
}
