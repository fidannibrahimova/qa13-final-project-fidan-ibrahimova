package api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestDataUtil;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class AccountApiTest {
    private String email;
    private static final String PASSWORD = "test123";

    @BeforeClass
    public void setUp(){
        RestAssured.baseURI = "https://automationexercise.com/api";
        email = TestDataUtil.generateUniqueEmail();

    }

    @Test(priority = 1, groups = {"api", "smoke"})
    public void verifyCreateAccount() {
        Map<String, String> accountData = buildAccountData();

        Response response = given().formParams(accountData).when().post("/createAccount");
        Assert.assertEquals(response.getStatusCode(), 200, "HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 201, "Response code is not 201");
        Assert.assertEquals(json.getString("message"), "User created!", "Message is not as expected");
    }

    @Test(priority = 2, groups = {"api", "smoke"})
    public void verifyLoginWithValidCredentials() {
        Response response = given()
                .formParam("email", email)
                .formParam("password", PASSWORD)
                .when().post("/verifyLogin");
        Assert.assertEquals(response.getStatusCode(), 200, "HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200, "Response code is not 200");
        Assert.assertEquals(json.getString("message"), "User exists!", "Message is not as expected");
    }

    @Test(priority = 3, groups = {"api", "regression"})
    public void verifyGetUserDetailByEmail(){
        Response response = given()
                .queryParam("email",email).when().get("/getUserDetailByEmail");
        Assert.assertEquals(response.getStatusCode(),200,"HTTP code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200,"Response code is not 200");
        Assert.assertEquals(json.getString("user.email"),email,"User email is not as expected");
    }

    @Test(priority = 4, groups = {"api", "regression"})
    public void verifyUpdateAccount() {
        Map<String, String> accountData = buildAccountData();
        accountData.put("city", "San Francisco");

        Response response = given().formParams(accountData).when().put("/updateAccount");
        Assert.assertEquals(response.getStatusCode(), 200, "HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200, "Response code is not 200");
        Assert.assertEquals(json.getString("message"), "User updated!", "Message is not as expected");
    }

    @Test(priority = 5, groups = {"api", "smoke"})
    public void verifyDeleteAccount() {
        Response response = given()
                .formParam("email", email)
                .formParam("password", PASSWORD)
                .when().delete("/deleteAccount");
        Assert.assertEquals(response.getStatusCode(), 200, "HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200, "Response code is not 200");
        Assert.assertEquals(json.getString("message"), "Account deleted!", "Message is not as expected");
    }

    @Test(groups = {"api", "regression"})
    public void verifyDeleteToVerifyLoginNotSupported(){
        Response response = given().when().delete("/verifyLogin");
        Assert.assertEquals(response.getStatusCode(),200,"HTTP code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 405, "Response code is not 405");
        Assert.assertEquals(json.getString("message"),"This request method is not supported.", "Message is not as expected");
    }

    @Test(groups = {"api", "regression"})
    public void verifyLoginWithoutEmail(){
        Response response = given()
                .formParam("password", PASSWORD)
                .when().post("/verifyLogin");
        Assert.assertEquals(response.getStatusCode(), 200,"HTTP code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"),400, "Response code is not 400");
        Assert.assertEquals(json.getString("message"),"Bad request, email or password parameter is missing in POST request.", "Message is not as expected");
    }

    @Test(groups = {"api", "regression"})
    public void verifyLoginWithInvalidCredentials(){
        Response response = given()
                .formParam("email", "wrongemail@test.com")
                .formParam("password","wrongpassword")
                .when().post("/verifyLogin");
        Assert.assertEquals(response.getStatusCode(),200,"HTTP code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"),404,"Response code is not 404");
        Assert.assertEquals(json.getString("message"),"User not found!", "Message is not as expected");
    }

    private Map<String, String> buildAccountData() {
        Map<String, String> accountData = new HashMap<>();
        accountData.put("name", "Fidan");
        accountData.put("email", email);
        accountData.put("password", PASSWORD);
        accountData.put("title", "Mrs");
        accountData.put("birth_date", "22");
        accountData.put("birth_month", "June");
        accountData.put("birth_year", "2004");
        accountData.put("firstname", "Fidan");
        accountData.put("lastname", "Ibrahimova");
        accountData.put("company", "Test Company");
        accountData.put("address1", "123 Main Street");
        accountData.put("address2", "Apt 1");
        accountData.put("country", "United States");
        accountData.put("zipcode", "90001");
        accountData.put("state", "California");
        accountData.put("city", "Los Angeles");
        accountData.put("mobile_number", "5551234567");
        return accountData;
    }
}
