package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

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
}
