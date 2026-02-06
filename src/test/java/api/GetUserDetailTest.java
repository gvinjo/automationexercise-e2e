package api;

import base.BaseAPI;
import org.testng.annotations.Test;

public class GetUserDetailTest extends BaseAPI {

    @Test
    public void getUserDetails() {
        request
            .get("/getUserDetailByEmail")
            .then()
            .statusCode(200);
    }
}
