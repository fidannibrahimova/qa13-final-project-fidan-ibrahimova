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

    @Test(groups = {"api", "regression"})
    public void verifyPostToProductsListNotSupported(){
        Response response = given().when().post("/productsList");
        Assert.assertEquals(response.getStatusCode(), 200, "HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 405, "Response code is not 405");
        Assert.assertEquals(json.getString("message"), "This request method is not supported.", "Message is not as expected");
    }

    @Test(groups = {"api", "regression"})
    public void verifyGetAllBrandsList(){
        Response response = given().when().get("/brandsList");
        Assert.assertEquals(response.getStatusCode(), 200, "HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200, "Response code is not as expected");

        List<Object> brands = json.getList("brands");
        Assert.assertFalse(brands.isEmpty(), "Brands list is empty");
    }

    @Test(groups = {"api", "smoke"})
    public void verifySearchProduct(){
        Response response = given().formParam("search_product", "jeans").when().post("/searchProduct");
        Assert.assertEquals(response.getStatusCode(),200, "HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200, "Response code is not 200");

        List<Object> products = json.getList("products");
        Assert.assertFalse(products.isEmpty(), "Searched products list is empty");
    }

    @Test(groups = {"api", "regression"})
    public void verifySearchProductWithoutParameter(){
        Response response = given().when().post("/searchProduct");
        Assert.assertEquals(response.getStatusCode(), 200, "HTTP code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 400, "Response code is not 400");
        Assert.assertEquals(json.getString("message"),"Bad request, search_product parameter is missing in POST request.", "Message is not as expected");
    }

    @Test(groups = {"api", "regression"})
    public void verifyPutToBrandsListNotSupported(){
        Response response = given().when().put("/brandsList");
        Assert.assertEquals(response.getStatusCode(),200,"HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"),405, "Response code is not 405");
        Assert.assertEquals(json.getString("message"),"This request method is not supported.", "Message is not as expected");
    }
}
