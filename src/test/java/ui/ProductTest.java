package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class ProductTest extends BaseTest {

    @DataProvider(name = "searchTerms")
    public Object[][] searchTerms() {
        return new Object[][] {
                {"jeans"},
                {"polo"},
                {"saree"}
        };
    }

    @Test(dataProvider = "searchTerms", groups = {"ui", "regression"})
    public void verifySearchProduct(String searchTerm){
        driver.get(BASE_URL + "/products");
        WebElement searchBar = driver.findElement(By.id("search_product"));
        searchBar.sendKeys(searchTerm);
        WebElement searchBtn = driver.findElement(By.id("submit_search"));
        searchBtn.click();
        WebElement searchedProductsText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(), 'Searched')]")));
        Assert.assertEquals(searchedProductsText.getText(), "SEARCHED PRODUCTS", "The searched products text is not as expected");
        List<WebElement> productNames = driver.findElements(By.cssSelector(".productinfo p"));
        Assert.assertFalse(productNames.isEmpty(), "No products found");
        for(WebElement product: productNames){
            String productName = product.getText().toLowerCase();
            Assert.assertTrue(productName.contains(searchTerm), "Product name does not contain search term: " +productName );
        }
    }
    @Test(groups = {"ui", "regression"})
    public void verifyProductDetails() {
        driver.get(BASE_URL + "/products");

        WebElement viewProductLink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/product_details/1']")));
        viewProductLink.click();

        WebElement productName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".product-information h2")));
        WebElement productCategory = driver.findElement(By.xpath("//div[@class='product-information']/p[contains(text(), 'Category')]"));
        WebElement productPrice = driver.findElement(By.cssSelector(".product-information span span"));
        WebElement productAvailability = driver.findElement(By.xpath("//b[text()='Availability:']"));
        WebElement productBrand = driver.findElement(By.xpath("//b[text()='Brand:']"));

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(productName.isDisplayed(), "Product name is not displayed");
        softAssert.assertTrue(productCategory.isDisplayed(), "Product category is not displayed");
        softAssert.assertTrue(productPrice.isDisplayed(), "Product price is not displayed");
        softAssert.assertTrue(productAvailability.isDisplayed(), "Product availability is not displayed");
        softAssert.assertTrue(productBrand.isDisplayed(), "Product brand is not displayed");
        softAssert.assertAll();
    }
}
