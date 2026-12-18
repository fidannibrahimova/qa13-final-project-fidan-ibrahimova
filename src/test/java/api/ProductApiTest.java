package api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class ProductApiTest {
    @BeforeClass
    public void setUp(){
        RestAssured.baseURI = "https://automationexercise.com/api";
    }

    @Test(groups = {"api", "smoke"})
    public void verifyGetAllProductsList(){
        Response response = given().when().get("/productsList");
        Assert.assertEquals(response.getStatusCode(), 200, "HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200, "Response code is not 200");

        List<Object> products = json.getList("products");
        Assert.assertFalse(products.isEmpty(), "Products list is empty");
    }
}
