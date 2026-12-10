package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {
    @Test(groups = {"ui", "regression"})
    public void verifySearchProduct(){
        String searchTerm = "top";
        driver.get(BASE_URL + "/products");
        WebElement searchBar = driver.findElement(By.id("search_product"));
        searchBar.sendKeys(searchTerm);
        WebElement searchBtn = driver.findElement(By.id("submit_search"));
        searchBtn.click();
        WebElement searchedProductsText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(), 'Searched')]")));
        Assert.assertEquals(searchedProductsText.getText(), "SEARCHED PRODUCTS", "The searched products text is not as expected");

    }
}
