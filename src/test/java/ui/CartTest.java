package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class CartTest extends BaseTest {
    @Test(groups = {"ui", "smoke"})
    public void verifyAddProductToCart(){
        driver.get(BASE_URL + "/products");
        WebElement blueTopImage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("img[src='/get_product_picture/1']")));
        String expectedPrice = driver.findElement(By.xpath("//img[@src='/get_product_picture/1']/following-sibling::h2")).getText();
        String expectedName = driver.findElement(By.xpath("//img[@src='/get_product_picture/1']/following-sibling::p")).getText();
        Actions actions = new Actions(driver);
        actions.moveToElement(blueTopImage).perform();
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".product-overlay a[data-product-id='1']")));
        addToCartBtn.click();
        WebElement viewCartLink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#cartModal a[href='/view_cart']")));
        viewCartLink.click();
        WebElement cartProductName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#product-1 .cart_description a")));
        WebElement cartProductPrice = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#product-1 .cart_price p")));
        WebElement cartProductQuantity = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#product-1 .cart_quantity button")));
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(cartProductName.getText(), expectedName, "The product name is not as expected");
        softAssert.assertEquals(cartProductPrice.getText(), expectedPrice,"The product price is not as expected");
        softAssert.assertEquals(cartProductQuantity.getText(), "1", "The product quantity is not as expected");
        softAssert.assertAll();
    }

    @Test(groups = {"ui", "regression"})
    public void verifyRemoveProductFromCart(){
        driver.get(BASE_URL + "/products");
        WebElement blueTopImage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("img[src='/get_product_picture/1']")));
        Actions actions = new Actions(driver);
        actions.moveToElement(blueTopImage).perform();
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".product-overlay a[data-product-id='1']")));
        addToCartBtn.click();
        WebElement viewCartLink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#cartModal a[href='/view_cart']")));
        viewCartLink.click();
        WebElement blueTopDeleteBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#product-1 .cart_quantity_delete")));
        blueTopDeleteBtn.click();
        WebElement emptyCartMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//b[contains(text(), 'empty')]")));
        Assert.assertEquals(emptyCartMessage.getText(), "Cart is empty!", "The delete message is not as expected");
    }
}
