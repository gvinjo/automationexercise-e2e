package api;

import base.BaseAPI;
import org.testng.annotations.Test;

public class UpdateUserTest extends BaseAPI {

    @Test
    public void updateUser() {
        request
            .param("name", "UpdatedUser")
            .put("/updateAccount")
            .then()
            .statusCode(200);
    }
}
