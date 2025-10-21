package tests;

import base.TestBase;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.UserPayload;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class UserTests extends TestBase {

    UserPayload user = new UserPayload();

    public UserTests() {
        user.id = 1001;
        user.username = "tester";
        user.firstName = "Test";
        user.lastName = "User";
        user.email = "testuser@example.com";
        user.password = "password123";
        user.phone = "1234567890";
        user.userStatus = 1;
    }

    @Test(priority = 1)
    public void testCreateUser() {
        Response response = given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/user");

        assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.getBody().asString().contains("message"));
    }

    @Test(priority = 2)
    public void testGetUserByUsername() {
        Response response = given()
                .pathParam("username", user.username)
                .when()
                .get("/user/{username}");

        Assert.assertEquals(response.getStatusCode(), 200);
        assertEquals(response.jsonPath().getString("username"), user.username);
    }

    @Test(priority = 3)
    public void testUpdateUser() {
        user.firstName = "UpdatedName";
        user.email = "updated@example.com";

        Response response = given()
                .contentType(ContentType.JSON)
                .pathParam("username", user.username)
                .body(user)
                .when()
                .put("/user/{username}");

        assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 4)
    public void testDeleteUser() {
        Response response = given()
                .pathParam("username", user.username)
                .when()
                .delete("/user/{username}");

        assertEquals(response.getStatusCode(), 200);
    }
}
