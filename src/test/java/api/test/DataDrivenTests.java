package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.payload.User;
import api.endpoints.UserEndPoints;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DataDrivenTests {

    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testPostUser(String userID, String userName, String fname, String lname,
                             String useremail, String pwd, String ph) {
        User userPayload = new User();
        userPayload.setId(Integer.parseInt(userID));
        userPayload.setUsername(userName);
        userPayload.setFirstName(fname);
        userPayload.setLastName(lname);
        userPayload.setEmail(useremail);
        userPayload.setPassword(pwd);
        userPayload.setPhone(ph);

        Response response = UserEndPoints.createUser(userPayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
    public void testGetUserByName(String userName) {
        Response response = UserEndPoints.readUser(userName);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 3, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testUpdateUser(String userID, String userName, String fname, String lname,
                               String useremail, String pwd, String ph) {
        User userPayload = new User();
        userPayload.setId(Integer.parseInt(userID));
        userPayload.setUsername(userName);
        userPayload.setFirstName(fname + "_Updated");
        userPayload.setLastName(lname + "_Updated");
        userPayload.setEmail("updated_" + useremail);
        userPayload.setPassword(pwd);
        userPayload.setPhone(ph);

        Response response = UserEndPoints.updateUser(userName, userPayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);

        // Verify update
        Response responseAfterUpdate = UserEndPoints.readUser(userName);
        responseAfterUpdate.then().log().all();
        Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
    }

    @Test(priority = 4, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
    public void testDeleteUser(String userName) {
        Response response = UserEndPoints.deleteUser(userName);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);

        // Verify deletion
        Response responseAfterDelete = UserEndPoints.readUser(userName);
        Assert.assertEquals(responseAfterDelete.getStatusCode(), 404);
    }
}
