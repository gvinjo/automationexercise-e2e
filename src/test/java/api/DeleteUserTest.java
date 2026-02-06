package api;

import base.BaseAPI;
import org.testng.annotations.Test;

public class DeleteUserTest extends BaseAPI {

    @Test
    public void deleteUser() {
        request
            .delete("/deleteAccount")
            .then()
            .statusCode(200);
    }
}
